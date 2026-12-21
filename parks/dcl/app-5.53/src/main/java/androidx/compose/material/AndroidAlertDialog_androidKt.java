package androidx.compose.material;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import apptentive.com.android.encryption.AESEncryption23;
import apptentive.com.android.encryption.KeyResolver23;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidAlertDialog.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0096\u0001\u0010\u0012\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0084\u0001\u0010\u0012\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "confirmButton", "Landroidx/compose/ui/Modifier;", "modifier", "dismissButton", "title", "text", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "contentColor", "Landroidx/compose/ui/window/DialogProperties;", "properties", "AlertDialog-6oU6zVQ", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/ui/window/DialogProperties;Landroidx/compose/runtime/Composer;II)V", "AlertDialog", "buttons", "AlertDialog-wqdebIU", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/ui/window/DialogProperties;Landroidx/compose/runtime/Composer;II)V", "material_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidAlertDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAlertDialog.android.kt\nandroidx/compose/material/AndroidAlertDialog_androidKt\n+ 2 AlertDialog.kt\nandroidx/compose/material/AlertDialogKt\n*L\n1#1,78:1\n150#2,19:79\n183#2,11:98\n*S KotlinDebug\n*F\n+ 1 AndroidAlertDialog.android.kt\nandroidx/compose/material/AndroidAlertDialog_androidKt\n*L\n42#1:79,19\n67#1:98,11\n*E\n"})
public final class AndroidAlertDialog_androidKt {
    /* JADX WARN: Code duplicated, block: B:101:0x0119  */
    /* JADX WARN: Code duplicated, block: B:103:0x0120  */
    /* JADX WARN: Code duplicated, block: B:105:0x0124  */
    /* JADX WARN: Code duplicated, block: B:107:0x012e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0131  */
    /* JADX WARN: Code duplicated, block: B:112:0x013f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0141  */
    /* JADX WARN: Code duplicated, block: B:116:0x014a  */
    /* JADX WARN: Code duplicated, block: B:118:0x015a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0188 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x018a  */
    /* JADX WARN: Code duplicated, block: B:135:0x0190  */
    /* JADX WARN: Code duplicated, block: B:137:0x0193  */
    /* JADX WARN: Code duplicated, block: B:139:0x0196  */
    /* JADX WARN: Code duplicated, block: B:142:0x019c  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:154:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:157:0x020a  */
    /* JADX WARN: Code duplicated, block: B:160:0x0255  */
    /* JADX WARN: Code duplicated, block: B:162:0x0268  */
    /* JADX WARN: Code duplicated, block: B:165:0x027e  */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x009f  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00df  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:96:0x0108  */
    /* JADX WARN: Code duplicated, block: B:98:0x010d  */
    /* JADX INFO: renamed from: AlertDialog-6oU6zVQ, reason: not valid java name */
    public static final void m709AlertDialog6oU6zVQ(final Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> function2, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, Shape shape, long j, long j2, DialogProperties dialogProperties, Composer composer, final int i, final int i2) {
        Function0<Unit> function1;
        int i3;
        Modifier modifier2;
        int i4;
        final Function2<? super Composer, ? super Integer, Unit> function6;
        int i5;
        int i6;
        Function2<? super Composer, ? super Integer, Unit> function7;
        int i7;
        int i8;
        Function2<? super Composer, ? super Integer, Unit> function8;
        int i9;
        Shape medium;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        final Function2<? super Composer, ? super Integer, Unit> function9;
        final Function2<? super Composer, ? super Integer, Unit> function10;
        final Function2<? super Composer, ? super Integer, Unit> function11;
        final Shape shape2;
        final long j3;
        final long j4;
        final DialogProperties dialogProperties2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long jM731getSurface0d7_KjU;
        long jM745contentColorForek8zF_U;
        DialogProperties dialogProperties3;
        long j5;
        Function2<? super Composer, ? super Integer, Unit> function12;
        int i15;
        long j6;
        Modifier modifier4;
        Function2<? super Composer, ? super Integer, Unit> function13;
        Shape shape3;
        int i16;
        int i17;
        Composer composerStartRestartGroup = composer.startRestartGroup(-606536823);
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
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        int i18 = i2 & 4;
        if (i18 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? KeyResolver23.KEY_LENGTH : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function6 = function3;
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        function7 = function4;
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        if ((196608 & i) == 0) {
                            function8 = function5;
                            if (composerStartRestartGroup.changedInstance(function8)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                            i3 |= i9;
                        }
                        if ((1572864 & i) == 0) {
                            if ((i2 & 64) == 0) {
                                medium = shape;
                                int i19 = composerStartRestartGroup.changed(medium) ? 1048576 : 524288;
                                i3 |= i19;
                            } else {
                                medium = shape;
                            }
                            i3 |= i19;
                        } else {
                            medium = shape;
                        }
                        if ((i & 12582912) == 0) {
                            if ((i2 & 128) == 0) {
                                i17 = i3;
                                i11 = i18;
                                int i20 = composerStartRestartGroup.changed(j) ? 8388608 : 4194304;
                                i10 = i17 | i20;
                            } else {
                                i17 = i3;
                                i11 = i18;
                            }
                            i10 = i17 | i20;
                        } else {
                            i10 = i3;
                            i11 = i18;
                        }
                        if ((i & 100663296) == 0) {
                            int i21 = i10;
                            if ((i2 & KeyResolver23.KEY_LENGTH) == 0 || !composerStartRestartGroup.changed(j2)) {
                                i16 = 33554432;
                            } else {
                                i16 = 67108864;
                            }
                            i10 = i21 | i16;
                        }
                        i12 = i10;
                        i13 = i2 & AESEncryption23.CIPHER_CHUNK;
                        if (i13 != 0) {
                            if ((i & 805306368) == 0) {
                                if (composerStartRestartGroup.changed(dialogProperties)) {
                                    i14 = 536870912;
                                } else {
                                    i14 = 268435456;
                                }
                                i12 |= i14;
                            }
                            if ((i12 & 306783379) != 306783378) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                                composer2 = composerStartRestartGroup;
                                composer2.skipToGroupEnd();
                                modifier3 = modifier2;
                                function9 = function6;
                                function10 = function7;
                                function11 = function8;
                                shape2 = medium;
                                j3 = j;
                                j4 = j2;
                                dialogProperties2 = dialogProperties;
                            } else {
                                composerStartRestartGroup.startDefaults();
                                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    if (i11 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i4 != 0) {
                                        function6 = null;
                                    }
                                    if (i6 != 0) {
                                        function7 = null;
                                    }
                                    if (i8 != 0) {
                                        function8 = null;
                                    }
                                    if ((i2 & 64) != 0) {
                                        i12 &= -3670017;
                                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                                    }
                                    if ((i2 & 128) != 0) {
                                        i12 &= -29360129;
                                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                    } else {
                                        jM731getSurface0d7_KjU = j;
                                    }
                                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                        i12 &= -234881025;
                                    } else {
                                        jM745contentColorForek8zF_U = j2;
                                    }
                                    if (i13 != 0) {
                                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                                    } else {
                                        dialogProperties3 = dialogProperties;
                                    }
                                    j5 = jM731getSurface0d7_KjU;
                                    function12 = function7;
                                    i15 = i12;
                                    j6 = jM745contentColorForek8zF_U;
                                    modifier4 = modifier2;
                                    function13 = function8;
                                    shape3 = medium;
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i2 & 64) != 0) {
                                        i12 &= -3670017;
                                    }
                                    if ((i2 & 128) != 0) {
                                        i12 &= -29360129;
                                    }
                                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                        i12 &= -234881025;
                                    }
                                    j5 = j;
                                    j6 = j2;
                                    dialogProperties3 = dialogProperties;
                                    function12 = function7;
                                    function13 = function8;
                                    shape3 = medium;
                                    i15 = i12;
                                    modifier4 = modifier2;
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                                }
                                int i22 = (2147483646 & i15) >> 3;
                                composer2 = composerStartRestartGroup;
                                m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i23) {
                                        if (composer3.shouldExecute((i23 & 3) != 2, i23 & 1)) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1167440211, i23, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                            }
                                            float f = 8;
                                            Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                            final Function2<Composer, Integer, Unit> function14 = function6;
                                            final Function2<Composer, Integer, Unit> function15 = function2;
                                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                            }
                                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                            AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(2);
                                                }

                                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(Composer composer4, int i24) {
                                                    if (!composer4.shouldExecute((i24 & 3) != 2, i24 & 1)) {
                                                        composer4.skipToGroupEnd();
                                                        return;
                                                    }
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventStart(-563890224, i24, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                                    }
                                                    Function2<Composer, Integer, Unit> function16 = function14;
                                                    if (function16 == null) {
                                                        composer4.startReplaceGroup(-1324738946);
                                                    } else {
                                                        composer4.startReplaceGroup(1481287139);
                                                        function16.invoke(composer4, 0);
                                                    }
                                                    composer4.endReplaceGroup();
                                                    function15.invoke(composer4, 0);
                                                    if (ComposerKt.isTraceInProgress()) {
                                                        ComposerKt.traceEventEnd();
                                                    }
                                                }
                                            }, composer3, 54), composer3, 438);
                                            composer3.endNode();
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i22 & 7168) | (57344 & i22) | (458752 & i22) | (3670016 & i22) | (29360128 & i22) | (i22 & 234881024), 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                function9 = function6;
                                modifier3 = modifier4;
                                function10 = function12;
                                function11 = function13;
                                shape2 = shape3;
                                j3 = j5;
                                j4 = j6;
                                dialogProperties2 = dialogProperties3;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i23) {
                                        AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                    }
                                });
                            }
                        }
                        i12 |= 805306368;
                        if ((i12 & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            modifier3 = modifier2;
                            function9 = function6;
                            function10 = function7;
                            function11 = function8;
                            shape2 = medium;
                            j3 = j;
                            j4 = j2;
                            dialogProperties2 = dialogProperties;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i11 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    function6 = null;
                                }
                                if (i6 != 0) {
                                    function7 = null;
                                }
                                if (i8 != 0) {
                                    function8 = null;
                                }
                                if ((i2 & 64) != 0) {
                                    i12 &= -3670017;
                                    medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                                }
                                if ((i2 & 128) != 0) {
                                    i12 &= -29360129;
                                    jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                } else {
                                    jM731getSurface0d7_KjU = j;
                                }
                                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                    i12 &= -234881025;
                                } else {
                                    jM745contentColorForek8zF_U = j2;
                                }
                                if (i13 != 0) {
                                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    dialogProperties3 = dialogProperties;
                                }
                                j5 = jM731getSurface0d7_KjU;
                                function12 = function7;
                                i15 = i12;
                                j6 = jM745contentColorForek8zF_U;
                                modifier4 = modifier2;
                                function13 = function8;
                                shape3 = medium;
                            } else {
                                if (i11 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    function6 = null;
                                }
                                if (i6 != 0) {
                                    function7 = null;
                                }
                                if (i8 != 0) {
                                    function8 = null;
                                }
                                if ((i2 & 64) != 0) {
                                    i12 &= -3670017;
                                    medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                                }
                                if ((i2 & 128) != 0) {
                                    i12 &= -29360129;
                                    jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                } else {
                                    jM731getSurface0d7_KjU = j;
                                }
                                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                    i12 &= -234881025;
                                } else {
                                    jM745contentColorForek8zF_U = j2;
                                }
                                if (i13 != 0) {
                                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    dialogProperties3 = dialogProperties;
                                }
                                j5 = jM731getSurface0d7_KjU;
                                function12 = function7;
                                i15 = i12;
                                j6 = jM745contentColorForek8zF_U;
                                modifier4 = modifier2;
                                function13 = function8;
                                shape3 = medium;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                            }
                            int i23 = (2147483646 & i15) >> 3;
                            composer2 = composerStartRestartGroup;
                            m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                                    if (composer3.shouldExecute((i24 & 3) != 2, i24 & 1)) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1167440211, i24, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                        }
                                        float f = 8;
                                        Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                        final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                        final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                        AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                invoke((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer4, int i25) {
                                                if (!composer4.shouldExecute((i25 & 3) != 2, i25 & 1)) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-563890224, i25, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                                }
                                                Function2<Composer, Integer, Unit> function16 = function14;
                                                if (function16 == null) {
                                                    composer4.startReplaceGroup(-1324738946);
                                                } else {
                                                    composer4.startReplaceGroup(1481287139);
                                                    function16.invoke(composer4, 0);
                                                }
                                                composer4.endReplaceGroup();
                                                function15.invoke(composer4, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composer3, 54), composer3, 438);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i23 & 7168) | (57344 & i23) | (458752 & i23) | (3670016 & i23) | (29360128 & i23) | (i23 & 234881024), 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function9 = function6;
                            modifier3 = modifier4;
                            function10 = function12;
                            function11 = function13;
                            shape2 = shape3;
                            j3 = j5;
                            j4 = j6;
                            dialogProperties2 = dialogProperties3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                                    AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i3 |= 196608;
                    function8 = function5;
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            medium = shape;
                            if (composerStartRestartGroup.changed(medium)) {
                            }
                            i3 |= i19;
                        } else {
                            medium = shape;
                        }
                        i3 |= i19;
                    } else {
                        medium = shape;
                    }
                    if ((i & 12582912) == 0) {
                        if ((i2 & 128) == 0) {
                            i17 = i3;
                            i11 = i18;
                            if (composerStartRestartGroup.changed(j)) {
                            }
                            i10 = i17 | i20;
                        } else {
                            i17 = i3;
                            i11 = i18;
                        }
                        i10 = i17 | i20;
                    } else {
                        i10 = i3;
                        i11 = i18;
                    }
                    if ((i & 100663296) == 0) {
                        int i24 = i10;
                        if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                            i16 = 33554432;
                        } else {
                            i16 = 33554432;
                        }
                        i10 = i24 | i16;
                    }
                    i12 = i10;
                    i13 = i2 & AESEncryption23.CIPHER_CHUNK;
                    if (i13 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changed(dialogProperties)) {
                                i14 = 536870912;
                            } else {
                                i14 = 268435456;
                            }
                            i12 |= i14;
                        }
                        if ((i12 & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            modifier3 = modifier2;
                            function9 = function6;
                            function10 = function7;
                            function11 = function8;
                            shape2 = medium;
                            j3 = j;
                            j4 = j2;
                            dialogProperties2 = dialogProperties;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i11 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    function6 = null;
                                }
                                if (i6 != 0) {
                                    function7 = null;
                                }
                                if (i8 != 0) {
                                    function8 = null;
                                }
                                if ((i2 & 64) != 0) {
                                    i12 &= -3670017;
                                    medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                                }
                                if ((i2 & 128) != 0) {
                                    i12 &= -29360129;
                                    jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                } else {
                                    jM731getSurface0d7_KjU = j;
                                }
                                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                    i12 &= -234881025;
                                } else {
                                    jM745contentColorForek8zF_U = j2;
                                }
                                if (i13 != 0) {
                                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    dialogProperties3 = dialogProperties;
                                }
                                j5 = jM731getSurface0d7_KjU;
                                function12 = function7;
                                i15 = i12;
                                j6 = jM745contentColorForek8zF_U;
                                modifier4 = modifier2;
                                function13 = function8;
                                shape3 = medium;
                            } else {
                                if (i11 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    function6 = null;
                                }
                                if (i6 != 0) {
                                    function7 = null;
                                }
                                if (i8 != 0) {
                                    function8 = null;
                                }
                                if ((i2 & 64) != 0) {
                                    i12 &= -3670017;
                                    medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                                }
                                if ((i2 & 128) != 0) {
                                    i12 &= -29360129;
                                    jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                } else {
                                    jM731getSurface0d7_KjU = j;
                                }
                                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                    i12 &= -234881025;
                                } else {
                                    jM745contentColorForek8zF_U = j2;
                                }
                                if (i13 != 0) {
                                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    dialogProperties3 = dialogProperties;
                                }
                                j5 = jM731getSurface0d7_KjU;
                                function12 = function7;
                                i15 = i12;
                                j6 = jM745contentColorForek8zF_U;
                                modifier4 = modifier2;
                                function13 = function8;
                                shape3 = medium;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                            }
                            int i25 = (2147483646 & i15) >> 3;
                            composer2 = composerStartRestartGroup;
                            m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                                    if (composer3.shouldExecute((i26 & 3) != 2, i26 & 1)) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1167440211, i26, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                        }
                                        float f = 8;
                                        Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                        final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                        final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                        AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                invoke((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer4, int i27) {
                                                if (!composer4.shouldExecute((i27 & 3) != 2, i27 & 1)) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-563890224, i27, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                                }
                                                Function2<Composer, Integer, Unit> function16 = function14;
                                                if (function16 == null) {
                                                    composer4.startReplaceGroup(-1324738946);
                                                } else {
                                                    composer4.startReplaceGroup(1481287139);
                                                    function16.invoke(composer4, 0);
                                                }
                                                composer4.endReplaceGroup();
                                                function15.invoke(composer4, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composer3, 54), composer3, 438);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i25 & 7168) | (57344 & i25) | (458752 & i25) | (3670016 & i25) | (29360128 & i25) | (i25 & 234881024), 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function9 = function6;
                            modifier3 = modifier4;
                            function10 = function12;
                            function11 = function13;
                            shape2 = shape3;
                            j3 = j5;
                            j4 = j6;
                            dialogProperties2 = dialogProperties3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                                    AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i12 |= 805306368;
                    if ((i12 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                        shape2 = medium;
                        j3 = j;
                        j4 = j2;
                        dialogProperties2 = dialogProperties;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        } else {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                        }
                        int i26 = (2147483646 & i15) >> 3;
                        composer2 = composerStartRestartGroup;
                        m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i27) {
                                if (composer3.shouldExecute((i27 & 3) != 2, i27 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1167440211, i27, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                    }
                                    float f = 8;
                                    Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                    final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                    final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer4, int i28) {
                                            if (!composer4.shouldExecute((i28 & 3) != 2, i28 & 1)) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-563890224, i28, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                            }
                                            Function2<Composer, Integer, Unit> function16 = function14;
                                            if (function16 == null) {
                                                composer4.startReplaceGroup(-1324738946);
                                            } else {
                                                composer4.startReplaceGroup(1481287139);
                                                function16.invoke(composer4, 0);
                                            }
                                            composer4.endReplaceGroup();
                                            function15.invoke(composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer3, 54), composer3, 438);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26) | (29360128 & i26) | (i26 & 234881024), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        modifier3 = modifier4;
                        function10 = function12;
                        function11 = function13;
                        shape2 = shape3;
                        j3 = j5;
                        j4 = j6;
                        dialogProperties2 = dialogProperties3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i27) {
                                AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                function7 = function4;
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        function8 = function5;
                        if (composerStartRestartGroup.changedInstance(function8)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            medium = shape;
                            if (composerStartRestartGroup.changed(medium)) {
                            }
                            i3 |= i19;
                        } else {
                            medium = shape;
                        }
                        i3 |= i19;
                    } else {
                        medium = shape;
                    }
                    if ((i & 12582912) == 0) {
                        if ((i2 & 128) == 0) {
                            i17 = i3;
                            i11 = i18;
                            if (composerStartRestartGroup.changed(j)) {
                            }
                            i10 = i17 | i20;
                        } else {
                            i17 = i3;
                            i11 = i18;
                        }
                        i10 = i17 | i20;
                    } else {
                        i10 = i3;
                        i11 = i18;
                    }
                    if ((i & 100663296) == 0) {
                        int i27 = i10;
                        if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                            i16 = 33554432;
                        } else {
                            i16 = 33554432;
                        }
                        i10 = i27 | i16;
                    }
                    i12 = i10;
                    i13 = i2 & AESEncryption23.CIPHER_CHUNK;
                    if (i13 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changed(dialogProperties)) {
                                i14 = 536870912;
                            } else {
                                i14 = 268435456;
                            }
                            i12 |= i14;
                        }
                        if ((i12 & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            modifier3 = modifier2;
                            function9 = function6;
                            function10 = function7;
                            function11 = function8;
                            shape2 = medium;
                            j3 = j;
                            j4 = j2;
                            dialogProperties2 = dialogProperties;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i11 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    function6 = null;
                                }
                                if (i6 != 0) {
                                    function7 = null;
                                }
                                if (i8 != 0) {
                                    function8 = null;
                                }
                                if ((i2 & 64) != 0) {
                                    i12 &= -3670017;
                                    medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                                }
                                if ((i2 & 128) != 0) {
                                    i12 &= -29360129;
                                    jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                } else {
                                    jM731getSurface0d7_KjU = j;
                                }
                                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                    i12 &= -234881025;
                                } else {
                                    jM745contentColorForek8zF_U = j2;
                                }
                                if (i13 != 0) {
                                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    dialogProperties3 = dialogProperties;
                                }
                                j5 = jM731getSurface0d7_KjU;
                                function12 = function7;
                                i15 = i12;
                                j6 = jM745contentColorForek8zF_U;
                                modifier4 = modifier2;
                                function13 = function8;
                                shape3 = medium;
                            } else {
                                if (i11 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    function6 = null;
                                }
                                if (i6 != 0) {
                                    function7 = null;
                                }
                                if (i8 != 0) {
                                    function8 = null;
                                }
                                if ((i2 & 64) != 0) {
                                    i12 &= -3670017;
                                    medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                                }
                                if ((i2 & 128) != 0) {
                                    i12 &= -29360129;
                                    jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                } else {
                                    jM731getSurface0d7_KjU = j;
                                }
                                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                    i12 &= -234881025;
                                } else {
                                    jM745contentColorForek8zF_U = j2;
                                }
                                if (i13 != 0) {
                                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    dialogProperties3 = dialogProperties;
                                }
                                j5 = jM731getSurface0d7_KjU;
                                function12 = function7;
                                i15 = i12;
                                j6 = jM745contentColorForek8zF_U;
                                modifier4 = modifier2;
                                function13 = function8;
                                shape3 = medium;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                            }
                            int i28 = (2147483646 & i15) >> 3;
                            composer2 = composerStartRestartGroup;
                            m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i29) {
                                    if (composer3.shouldExecute((i29 & 3) != 2, i29 & 1)) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1167440211, i29, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                        }
                                        float f = 8;
                                        Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                        final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                        final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                        AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                invoke((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer4, int i210) {
                                                if (!composer4.shouldExecute((i210 & 3) != 2, i210 & 1)) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-563890224, i210, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                                }
                                                Function2<Composer, Integer, Unit> function16 = function14;
                                                if (function16 == null) {
                                                    composer4.startReplaceGroup(-1324738946);
                                                } else {
                                                    composer4.startReplaceGroup(1481287139);
                                                    function16.invoke(composer4, 0);
                                                }
                                                composer4.endReplaceGroup();
                                                function15.invoke(composer4, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composer3, 54), composer3, 438);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (i28 & 234881024), 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function9 = function6;
                            modifier3 = modifier4;
                            function10 = function12;
                            function11 = function13;
                            shape2 = shape3;
                            j3 = j5;
                            j4 = j6;
                            dialogProperties2 = dialogProperties3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i29) {
                                    AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i12 |= 805306368;
                    if ((i12 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                        shape2 = medium;
                        j3 = j;
                        j4 = j2;
                        dialogProperties2 = dialogProperties;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        } else {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                        }
                        int i29 = (2147483646 & i15) >> 3;
                        composer2 = composerStartRestartGroup;
                        m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                                if (composer3.shouldExecute((i210 & 3) != 2, i210 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1167440211, i210, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                    }
                                    float f = 8;
                                    Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                    final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                    final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer4, int i211) {
                                            if (!composer4.shouldExecute((i211 & 3) != 2, i211 & 1)) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-563890224, i211, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                            }
                                            Function2<Composer, Integer, Unit> function16 = function14;
                                            if (function16 == null) {
                                                composer4.startReplaceGroup(-1324738946);
                                            } else {
                                                composer4.startReplaceGroup(1481287139);
                                                function16.invoke(composer4, 0);
                                            }
                                            composer4.endReplaceGroup();
                                            function15.invoke(composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer3, 54), composer3, 438);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i29 & 7168) | (57344 & i29) | (458752 & i29) | (3670016 & i29) | (29360128 & i29) | (i29 & 234881024), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        modifier3 = modifier4;
                        function10 = function12;
                        function11 = function13;
                        shape2 = shape3;
                        j3 = j5;
                        j4 = j6;
                        dialogProperties2 = dialogProperties3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                                AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 196608;
                function8 = function5;
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        medium = shape;
                        if (composerStartRestartGroup.changed(medium)) {
                        }
                        i3 |= i19;
                    } else {
                        medium = shape;
                    }
                    i3 |= i19;
                } else {
                    medium = shape;
                }
                if ((i & 12582912) == 0) {
                    if ((i2 & 128) == 0) {
                        i17 = i3;
                        i11 = i18;
                        if (composerStartRestartGroup.changed(j)) {
                        }
                        i10 = i17 | i20;
                    } else {
                        i17 = i3;
                        i11 = i18;
                    }
                    i10 = i17 | i20;
                } else {
                    i10 = i3;
                    i11 = i18;
                }
                if ((i & 100663296) == 0) {
                    int i210 = i10;
                    if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                        i16 = 33554432;
                    } else {
                        i16 = 33554432;
                    }
                    i10 = i210 | i16;
                }
                i12 = i10;
                i13 = i2 & AESEncryption23.CIPHER_CHUNK;
                if (i13 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(dialogProperties)) {
                            i14 = 536870912;
                        } else {
                            i14 = 268435456;
                        }
                        i12 |= i14;
                    }
                    if ((i12 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                        shape2 = medium;
                        j3 = j;
                        j4 = j2;
                        dialogProperties2 = dialogProperties;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        } else {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                        }
                        int i211 = (2147483646 & i15) >> 3;
                        composer2 = composerStartRestartGroup;
                        m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                                if (composer3.shouldExecute((i212 & 3) != 2, i212 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1167440211, i212, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                    }
                                    float f = 8;
                                    Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                    final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                    final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer4, int i213) {
                                            if (!composer4.shouldExecute((i213 & 3) != 2, i213 & 1)) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-563890224, i213, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                            }
                                            Function2<Composer, Integer, Unit> function16 = function14;
                                            if (function16 == null) {
                                                composer4.startReplaceGroup(-1324738946);
                                            } else {
                                                composer4.startReplaceGroup(1481287139);
                                                function16.invoke(composer4, 0);
                                            }
                                            composer4.endReplaceGroup();
                                            function15.invoke(composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer3, 54), composer3, 438);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i211 & 7168) | (57344 & i211) | (458752 & i211) | (3670016 & i211) | (29360128 & i211) | (i211 & 234881024), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        modifier3 = modifier4;
                        function10 = function12;
                        function11 = function13;
                        shape2 = shape3;
                        j3 = j5;
                        j4 = j6;
                        dialogProperties2 = dialogProperties3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                                AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i12 |= 805306368;
                if ((i12 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                    shape2 = medium;
                    j3 = j;
                    j4 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                    }
                    int i212 = (2147483646 & i15) >> 3;
                    composer2 = composerStartRestartGroup;
                    m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i213) {
                            if (composer3.shouldExecute((i213 & 3) != 2, i213 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1167440211, i213, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                }
                                float f = 8;
                                Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer4, int i214) {
                                        if (!composer4.shouldExecute((i214 & 3) != 2, i214 & 1)) {
                                            composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-563890224, i214, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                        }
                                        Function2<Composer, Integer, Unit> function16 = function14;
                                        if (function16 == null) {
                                            composer4.startReplaceGroup(-1324738946);
                                        } else {
                                            composer4.startReplaceGroup(1481287139);
                                            function16.invoke(composer4, 0);
                                        }
                                        composer4.endReplaceGroup();
                                        function15.invoke(composer4, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer3, 54), composer3, 438);
                                composer3.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i212 & 7168) | (57344 & i212) | (458752 & i212) | (3670016 & i212) | (29360128 & i212) | (i212 & 234881024), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    modifier3 = modifier4;
                    function10 = function12;
                    function11 = function13;
                    shape2 = shape3;
                    j3 = j5;
                    j4 = j6;
                    dialogProperties2 = dialogProperties3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i213) {
                            AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            function6 = function3;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function7 = function4;
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        function8 = function5;
                        if (composerStartRestartGroup.changedInstance(function8)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            medium = shape;
                            if (composerStartRestartGroup.changed(medium)) {
                            }
                            i3 |= i19;
                        } else {
                            medium = shape;
                        }
                        i3 |= i19;
                    } else {
                        medium = shape;
                    }
                    if ((i & 12582912) == 0) {
                        if ((i2 & 128) == 0) {
                            i17 = i3;
                            i11 = i18;
                            if (composerStartRestartGroup.changed(j)) {
                            }
                            i10 = i17 | i20;
                        } else {
                            i17 = i3;
                            i11 = i18;
                        }
                        i10 = i17 | i20;
                    } else {
                        i10 = i3;
                        i11 = i18;
                    }
                    if ((i & 100663296) == 0) {
                        int i213 = i10;
                        if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                            i16 = 33554432;
                        } else {
                            i16 = 33554432;
                        }
                        i10 = i213 | i16;
                    }
                    i12 = i10;
                    i13 = i2 & AESEncryption23.CIPHER_CHUNK;
                    if (i13 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changed(dialogProperties)) {
                                i14 = 536870912;
                            } else {
                                i14 = 268435456;
                            }
                            i12 |= i14;
                        }
                        if ((i12 & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            modifier3 = modifier2;
                            function9 = function6;
                            function10 = function7;
                            function11 = function8;
                            shape2 = medium;
                            j3 = j;
                            j4 = j2;
                            dialogProperties2 = dialogProperties;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i11 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    function6 = null;
                                }
                                if (i6 != 0) {
                                    function7 = null;
                                }
                                if (i8 != 0) {
                                    function8 = null;
                                }
                                if ((i2 & 64) != 0) {
                                    i12 &= -3670017;
                                    medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                                }
                                if ((i2 & 128) != 0) {
                                    i12 &= -29360129;
                                    jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                } else {
                                    jM731getSurface0d7_KjU = j;
                                }
                                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                    i12 &= -234881025;
                                } else {
                                    jM745contentColorForek8zF_U = j2;
                                }
                                if (i13 != 0) {
                                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    dialogProperties3 = dialogProperties;
                                }
                                j5 = jM731getSurface0d7_KjU;
                                function12 = function7;
                                i15 = i12;
                                j6 = jM745contentColorForek8zF_U;
                                modifier4 = modifier2;
                                function13 = function8;
                                shape3 = medium;
                            } else {
                                if (i11 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    function6 = null;
                                }
                                if (i6 != 0) {
                                    function7 = null;
                                }
                                if (i8 != 0) {
                                    function8 = null;
                                }
                                if ((i2 & 64) != 0) {
                                    i12 &= -3670017;
                                    medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                                }
                                if ((i2 & 128) != 0) {
                                    i12 &= -29360129;
                                    jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                } else {
                                    jM731getSurface0d7_KjU = j;
                                }
                                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                    i12 &= -234881025;
                                } else {
                                    jM745contentColorForek8zF_U = j2;
                                }
                                if (i13 != 0) {
                                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    dialogProperties3 = dialogProperties;
                                }
                                j5 = jM731getSurface0d7_KjU;
                                function12 = function7;
                                i15 = i12;
                                j6 = jM745contentColorForek8zF_U;
                                modifier4 = modifier2;
                                function13 = function8;
                                shape3 = medium;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                            }
                            int i214 = (2147483646 & i15) >> 3;
                            composer2 = composerStartRestartGroup;
                            m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i215) {
                                    if (composer3.shouldExecute((i215 & 3) != 2, i215 & 1)) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1167440211, i215, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                        }
                                        float f = 8;
                                        Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                        final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                        final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                        AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                invoke((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer4, int i216) {
                                                if (!composer4.shouldExecute((i216 & 3) != 2, i216 & 1)) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-563890224, i216, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                                }
                                                Function2<Composer, Integer, Unit> function16 = function14;
                                                if (function16 == null) {
                                                    composer4.startReplaceGroup(-1324738946);
                                                } else {
                                                    composer4.startReplaceGroup(1481287139);
                                                    function16.invoke(composer4, 0);
                                                }
                                                composer4.endReplaceGroup();
                                                function15.invoke(composer4, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composer3, 54), composer3, 438);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i214 & 7168) | (57344 & i214) | (458752 & i214) | (3670016 & i214) | (29360128 & i214) | (i214 & 234881024), 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function9 = function6;
                            modifier3 = modifier4;
                            function10 = function12;
                            function11 = function13;
                            shape2 = shape3;
                            j3 = j5;
                            j4 = j6;
                            dialogProperties2 = dialogProperties3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i215) {
                                    AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i12 |= 805306368;
                    if ((i12 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                        shape2 = medium;
                        j3 = j;
                        j4 = j2;
                        dialogProperties2 = dialogProperties;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        } else {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                        }
                        int i215 = (2147483646 & i15) >> 3;
                        composer2 = composerStartRestartGroup;
                        m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                                if (composer3.shouldExecute((i216 & 3) != 2, i216 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1167440211, i216, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                    }
                                    float f = 8;
                                    Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                    final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                    final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer4, int i217) {
                                            if (!composer4.shouldExecute((i217 & 3) != 2, i217 & 1)) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-563890224, i217, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                            }
                                            Function2<Composer, Integer, Unit> function16 = function14;
                                            if (function16 == null) {
                                                composer4.startReplaceGroup(-1324738946);
                                            } else {
                                                composer4.startReplaceGroup(1481287139);
                                                function16.invoke(composer4, 0);
                                            }
                                            composer4.endReplaceGroup();
                                            function15.invoke(composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer3, 54), composer3, 438);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i215 & 7168) | (57344 & i215) | (458752 & i215) | (3670016 & i215) | (29360128 & i215) | (i215 & 234881024), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        modifier3 = modifier4;
                        function10 = function12;
                        function11 = function13;
                        shape2 = shape3;
                        j3 = j5;
                        j4 = j6;
                        dialogProperties2 = dialogProperties3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                                AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 196608;
                function8 = function5;
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        medium = shape;
                        if (composerStartRestartGroup.changed(medium)) {
                        }
                        i3 |= i19;
                    } else {
                        medium = shape;
                    }
                    i3 |= i19;
                } else {
                    medium = shape;
                }
                if ((i & 12582912) == 0) {
                    if ((i2 & 128) == 0) {
                        i17 = i3;
                        i11 = i18;
                        if (composerStartRestartGroup.changed(j)) {
                        }
                        i10 = i17 | i20;
                    } else {
                        i17 = i3;
                        i11 = i18;
                    }
                    i10 = i17 | i20;
                } else {
                    i10 = i3;
                    i11 = i18;
                }
                if ((i & 100663296) == 0) {
                    int i216 = i10;
                    if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                        i16 = 33554432;
                    } else {
                        i16 = 33554432;
                    }
                    i10 = i216 | i16;
                }
                i12 = i10;
                i13 = i2 & AESEncryption23.CIPHER_CHUNK;
                if (i13 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(dialogProperties)) {
                            i14 = 536870912;
                        } else {
                            i14 = 268435456;
                        }
                        i12 |= i14;
                    }
                    if ((i12 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                        shape2 = medium;
                        j3 = j;
                        j4 = j2;
                        dialogProperties2 = dialogProperties;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        } else {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                        }
                        int i217 = (2147483646 & i15) >> 3;
                        composer2 = composerStartRestartGroup;
                        m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                                if (composer3.shouldExecute((i218 & 3) != 2, i218 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1167440211, i218, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                    }
                                    float f = 8;
                                    Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                    final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                    final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer4, int i219) {
                                            if (!composer4.shouldExecute((i219 & 3) != 2, i219 & 1)) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-563890224, i219, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                            }
                                            Function2<Composer, Integer, Unit> function16 = function14;
                                            if (function16 == null) {
                                                composer4.startReplaceGroup(-1324738946);
                                            } else {
                                                composer4.startReplaceGroup(1481287139);
                                                function16.invoke(composer4, 0);
                                            }
                                            composer4.endReplaceGroup();
                                            function15.invoke(composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer3, 54), composer3, 438);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i217 & 7168) | (57344 & i217) | (458752 & i217) | (3670016 & i217) | (29360128 & i217) | (i217 & 234881024), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        modifier3 = modifier4;
                        function10 = function12;
                        function11 = function13;
                        shape2 = shape3;
                        j3 = j5;
                        j4 = j6;
                        dialogProperties2 = dialogProperties3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                                AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i12 |= 805306368;
                if ((i12 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                    shape2 = medium;
                    j3 = j;
                    j4 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                    }
                    int i218 = (2147483646 & i15) >> 3;
                    composer2 = composerStartRestartGroup;
                    m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i219) {
                            if (composer3.shouldExecute((i219 & 3) != 2, i219 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1167440211, i219, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                }
                                float f = 8;
                                Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer4, int i2110) {
                                        if (!composer4.shouldExecute((i2110 & 3) != 2, i2110 & 1)) {
                                            composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-563890224, i2110, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                        }
                                        Function2<Composer, Integer, Unit> function16 = function14;
                                        if (function16 == null) {
                                            composer4.startReplaceGroup(-1324738946);
                                        } else {
                                            composer4.startReplaceGroup(1481287139);
                                            function16.invoke(composer4, 0);
                                        }
                                        composer4.endReplaceGroup();
                                        function15.invoke(composer4, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer3, 54), composer3, 438);
                                composer3.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i218 & 7168) | (57344 & i218) | (458752 & i218) | (3670016 & i218) | (29360128 & i218) | (i218 & 234881024), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    modifier3 = modifier4;
                    function10 = function12;
                    function11 = function13;
                    shape2 = shape3;
                    j3 = j5;
                    j4 = j6;
                    dialogProperties2 = dialogProperties3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i219) {
                            AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            function7 = function4;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    function8 = function5;
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        medium = shape;
                        if (composerStartRestartGroup.changed(medium)) {
                        }
                        i3 |= i19;
                    } else {
                        medium = shape;
                    }
                    i3 |= i19;
                } else {
                    medium = shape;
                }
                if ((i & 12582912) == 0) {
                    if ((i2 & 128) == 0) {
                        i17 = i3;
                        i11 = i18;
                        if (composerStartRestartGroup.changed(j)) {
                        }
                        i10 = i17 | i20;
                    } else {
                        i17 = i3;
                        i11 = i18;
                    }
                    i10 = i17 | i20;
                } else {
                    i10 = i3;
                    i11 = i18;
                }
                if ((i & 100663296) == 0) {
                    int i219 = i10;
                    if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                        i16 = 33554432;
                    } else {
                        i16 = 33554432;
                    }
                    i10 = i219 | i16;
                }
                i12 = i10;
                i13 = i2 & AESEncryption23.CIPHER_CHUNK;
                if (i13 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(dialogProperties)) {
                            i14 = 536870912;
                        } else {
                            i14 = 268435456;
                        }
                        i12 |= i14;
                    }
                    if ((i12 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                        shape2 = medium;
                        j3 = j;
                        j4 = j2;
                        dialogProperties2 = dialogProperties;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        } else {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                        }
                        int i2110 = (2147483646 & i15) >> 3;
                        composer2 = composerStartRestartGroup;
                        m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2111) {
                                if (composer3.shouldExecute((i2111 & 3) != 2, i2111 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1167440211, i2111, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                    }
                                    float f = 8;
                                    Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                    final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                    final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer4, int i2112) {
                                            if (!composer4.shouldExecute((i2112 & 3) != 2, i2112 & 1)) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-563890224, i2112, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                            }
                                            Function2<Composer, Integer, Unit> function16 = function14;
                                            if (function16 == null) {
                                                composer4.startReplaceGroup(-1324738946);
                                            } else {
                                                composer4.startReplaceGroup(1481287139);
                                                function16.invoke(composer4, 0);
                                            }
                                            composer4.endReplaceGroup();
                                            function15.invoke(composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer3, 54), composer3, 438);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i2110 & 7168) | (57344 & i2110) | (458752 & i2110) | (3670016 & i2110) | (29360128 & i2110) | (i2110 & 234881024), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        modifier3 = modifier4;
                        function10 = function12;
                        function11 = function13;
                        shape2 = shape3;
                        j3 = j5;
                        j4 = j6;
                        dialogProperties2 = dialogProperties3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i2111) {
                                AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i12 |= 805306368;
                if ((i12 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                    shape2 = medium;
                    j3 = j;
                    j4 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                    }
                    int i2111 = (2147483646 & i15) >> 3;
                    composer2 = composerStartRestartGroup;
                    m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                            if (composer3.shouldExecute((i2112 & 3) != 2, i2112 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1167440211, i2112, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                }
                                float f = 8;
                                Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer4, int i2113) {
                                        if (!composer4.shouldExecute((i2113 & 3) != 2, i2113 & 1)) {
                                            composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-563890224, i2113, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                        }
                                        Function2<Composer, Integer, Unit> function16 = function14;
                                        if (function16 == null) {
                                            composer4.startReplaceGroup(-1324738946);
                                        } else {
                                            composer4.startReplaceGroup(1481287139);
                                            function16.invoke(composer4, 0);
                                        }
                                        composer4.endReplaceGroup();
                                        function15.invoke(composer4, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer3, 54), composer3, 438);
                                composer3.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i2111 & 7168) | (57344 & i2111) | (458752 & i2111) | (3670016 & i2111) | (29360128 & i2111) | (i2111 & 234881024), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    modifier3 = modifier4;
                    function10 = function12;
                    function11 = function13;
                    shape2 = shape3;
                    j3 = j5;
                    j4 = j6;
                    dialogProperties2 = dialogProperties3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                            AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 196608;
            function8 = function5;
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    medium = shape;
                    if (composerStartRestartGroup.changed(medium)) {
                    }
                    i3 |= i19;
                } else {
                    medium = shape;
                }
                i3 |= i19;
            } else {
                medium = shape;
            }
            if ((i & 12582912) == 0) {
                if ((i2 & 128) == 0) {
                    i17 = i3;
                    i11 = i18;
                    if (composerStartRestartGroup.changed(j)) {
                    }
                    i10 = i17 | i20;
                } else {
                    i17 = i3;
                    i11 = i18;
                }
                i10 = i17 | i20;
            } else {
                i10 = i3;
                i11 = i18;
            }
            if ((i & 100663296) == 0) {
                int i2112 = i10;
                if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                    i16 = 33554432;
                } else {
                    i16 = 33554432;
                }
                i10 = i2112 | i16;
            }
            i12 = i10;
            i13 = i2 & AESEncryption23.CIPHER_CHUNK;
            if (i13 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(dialogProperties)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i12 |= i14;
                }
                if ((i12 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                    shape2 = medium;
                    j3 = j;
                    j4 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                    }
                    int i2113 = (2147483646 & i15) >> 3;
                    composer2 = composerStartRestartGroup;
                    m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                            if (composer3.shouldExecute((i2114 & 3) != 2, i2114 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1167440211, i2114, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                }
                                float f = 8;
                                Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer4, int i2115) {
                                        if (!composer4.shouldExecute((i2115 & 3) != 2, i2115 & 1)) {
                                            composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-563890224, i2115, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                        }
                                        Function2<Composer, Integer, Unit> function16 = function14;
                                        if (function16 == null) {
                                            composer4.startReplaceGroup(-1324738946);
                                        } else {
                                            composer4.startReplaceGroup(1481287139);
                                            function16.invoke(composer4, 0);
                                        }
                                        composer4.endReplaceGroup();
                                        function15.invoke(composer4, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer3, 54), composer3, 438);
                                composer3.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i2113 & 7168) | (57344 & i2113) | (458752 & i2113) | (3670016 & i2113) | (29360128 & i2113) | (i2113 & 234881024), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    modifier3 = modifier4;
                    function10 = function12;
                    function11 = function13;
                    shape2 = shape3;
                    j3 = j5;
                    j4 = j6;
                    dialogProperties2 = dialogProperties3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                            AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i12 |= 805306368;
            if ((i12 & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                function9 = function6;
                function10 = function7;
                function11 = function8;
                shape2 = medium;
                j3 = j;
                j4 = j2;
                dialogProperties2 = dialogProperties;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if (i6 != 0) {
                        function7 = null;
                    }
                    if (i8 != 0) {
                        function8 = null;
                    }
                    if ((i2 & 64) != 0) {
                        i12 &= -3670017;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 128) != 0) {
                        i12 &= -29360129;
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                        i12 &= -234881025;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i13 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                    j5 = jM731getSurface0d7_KjU;
                    function12 = function7;
                    i15 = i12;
                    j6 = jM745contentColorForek8zF_U;
                    modifier4 = modifier2;
                    function13 = function8;
                    shape3 = medium;
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if (i6 != 0) {
                        function7 = null;
                    }
                    if (i8 != 0) {
                        function8 = null;
                    }
                    if ((i2 & 64) != 0) {
                        i12 &= -3670017;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 128) != 0) {
                        i12 &= -29360129;
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                        i12 &= -234881025;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i13 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                    j5 = jM731getSurface0d7_KjU;
                    function12 = function7;
                    i15 = i12;
                    j6 = jM745contentColorForek8zF_U;
                    modifier4 = modifier2;
                    function13 = function8;
                    shape3 = medium;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                }
                int i2114 = (2147483646 & i15) >> 3;
                composer2 = composerStartRestartGroup;
                m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i2115) {
                        if (composer3.shouldExecute((i2115 & 3) != 2, i2115 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1167440211, i2115, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                            }
                            float f = 8;
                            Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                            final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                            final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer4, int i2116) {
                                    if (!composer4.shouldExecute((i2116 & 3) != 2, i2116 & 1)) {
                                        composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-563890224, i2116, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                    }
                                    Function2<Composer, Integer, Unit> function16 = function14;
                                    if (function16 == null) {
                                        composer4.startReplaceGroup(-1324738946);
                                    } else {
                                        composer4.startReplaceGroup(1481287139);
                                        function16.invoke(composer4, 0);
                                    }
                                    composer4.endReplaceGroup();
                                    function15.invoke(composer4, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 438);
                            composer3.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i2114 & 7168) | (57344 & i2114) | (458752 & i2114) | (3670016 & i2114) | (29360128 & i2114) | (i2114 & 234881024), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function9 = function6;
                modifier3 = modifier4;
                function10 = function12;
                function11 = function13;
                shape2 = shape3;
                j3 = j5;
                j4 = j6;
                dialogProperties2 = dialogProperties3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i2115) {
                        AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function6 = function3;
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function7 = function4;
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        function8 = function5;
                        if (composerStartRestartGroup.changedInstance(function8)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            medium = shape;
                            if (composerStartRestartGroup.changed(medium)) {
                            }
                            i3 |= i19;
                        } else {
                            medium = shape;
                        }
                        i3 |= i19;
                    } else {
                        medium = shape;
                    }
                    if ((i & 12582912) == 0) {
                        if ((i2 & 128) == 0) {
                            i17 = i3;
                            i11 = i18;
                            if (composerStartRestartGroup.changed(j)) {
                            }
                            i10 = i17 | i20;
                        } else {
                            i17 = i3;
                            i11 = i18;
                        }
                        i10 = i17 | i20;
                    } else {
                        i10 = i3;
                        i11 = i18;
                    }
                    if ((i & 100663296) == 0) {
                        int i2115 = i10;
                        if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                            i16 = 33554432;
                        } else {
                            i16 = 33554432;
                        }
                        i10 = i2115 | i16;
                    }
                    i12 = i10;
                    i13 = i2 & AESEncryption23.CIPHER_CHUNK;
                    if (i13 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changed(dialogProperties)) {
                                i14 = 536870912;
                            } else {
                                i14 = 268435456;
                            }
                            i12 |= i14;
                        }
                        if ((i12 & 306783379) != 306783378) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            modifier3 = modifier2;
                            function9 = function6;
                            function10 = function7;
                            function11 = function8;
                            shape2 = medium;
                            j3 = j;
                            j4 = j2;
                            dialogProperties2 = dialogProperties;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i11 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    function6 = null;
                                }
                                if (i6 != 0) {
                                    function7 = null;
                                }
                                if (i8 != 0) {
                                    function8 = null;
                                }
                                if ((i2 & 64) != 0) {
                                    i12 &= -3670017;
                                    medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                                }
                                if ((i2 & 128) != 0) {
                                    i12 &= -29360129;
                                    jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                } else {
                                    jM731getSurface0d7_KjU = j;
                                }
                                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                    i12 &= -234881025;
                                } else {
                                    jM745contentColorForek8zF_U = j2;
                                }
                                if (i13 != 0) {
                                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    dialogProperties3 = dialogProperties;
                                }
                                j5 = jM731getSurface0d7_KjU;
                                function12 = function7;
                                i15 = i12;
                                j6 = jM745contentColorForek8zF_U;
                                modifier4 = modifier2;
                                function13 = function8;
                                shape3 = medium;
                            } else {
                                if (i11 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i4 != 0) {
                                    function6 = null;
                                }
                                if (i6 != 0) {
                                    function7 = null;
                                }
                                if (i8 != 0) {
                                    function8 = null;
                                }
                                if ((i2 & 64) != 0) {
                                    i12 &= -3670017;
                                    medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                                }
                                if ((i2 & 128) != 0) {
                                    i12 &= -29360129;
                                    jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                } else {
                                    jM731getSurface0d7_KjU = j;
                                }
                                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                    i12 &= -234881025;
                                } else {
                                    jM745contentColorForek8zF_U = j2;
                                }
                                if (i13 != 0) {
                                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                                } else {
                                    dialogProperties3 = dialogProperties;
                                }
                                j5 = jM731getSurface0d7_KjU;
                                function12 = function7;
                                i15 = i12;
                                j6 = jM745contentColorForek8zF_U;
                                modifier4 = modifier2;
                                function13 = function8;
                                shape3 = medium;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                            }
                            int i2116 = (2147483646 & i15) >> 3;
                            composer2 = composerStartRestartGroup;
                            m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i2117) {
                                    if (composer3.shouldExecute((i2117 & 3) != 2, i2117 & 1)) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1167440211, i2117, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                        }
                                        float f = 8;
                                        Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                        final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                        final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                        Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                        AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                                invoke((Composer) obj, ((Number) obj2).intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer4, int i2118) {
                                                if (!composer4.shouldExecute((i2118 & 3) != 2, i2118 & 1)) {
                                                    composer4.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-563890224, i2118, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                                }
                                                Function2<Composer, Integer, Unit> function16 = function14;
                                                if (function16 == null) {
                                                    composer4.startReplaceGroup(-1324738946);
                                                } else {
                                                    composer4.startReplaceGroup(1481287139);
                                                    function16.invoke(composer4, 0);
                                                }
                                                composer4.endReplaceGroup();
                                                function15.invoke(composer4, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composer3, 54), composer3, 438);
                                        composer3.endNode();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i2116 & 7168) | (57344 & i2116) | (458752 & i2116) | (3670016 & i2116) | (29360128 & i2116) | (i2116 & 234881024), 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function9 = function6;
                            modifier3 = modifier4;
                            function10 = function12;
                            function11 = function13;
                            shape2 = shape3;
                            j3 = j5;
                            j4 = j6;
                            dialogProperties2 = dialogProperties3;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i2117) {
                                    AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i12 |= 805306368;
                    if ((i12 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                        shape2 = medium;
                        j3 = j;
                        j4 = j2;
                        dialogProperties2 = dialogProperties;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        } else {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                        }
                        int i2117 = (2147483646 & i15) >> 3;
                        composer2 = composerStartRestartGroup;
                        m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                                if (composer3.shouldExecute((i2118 & 3) != 2, i2118 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1167440211, i2118, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                    }
                                    float f = 8;
                                    Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                    final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                    final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer4, int i2119) {
                                            if (!composer4.shouldExecute((i2119 & 3) != 2, i2119 & 1)) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-563890224, i2119, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                            }
                                            Function2<Composer, Integer, Unit> function16 = function14;
                                            if (function16 == null) {
                                                composer4.startReplaceGroup(-1324738946);
                                            } else {
                                                composer4.startReplaceGroup(1481287139);
                                                function16.invoke(composer4, 0);
                                            }
                                            composer4.endReplaceGroup();
                                            function15.invoke(composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer3, 54), composer3, 438);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i2117 & 7168) | (57344 & i2117) | (458752 & i2117) | (3670016 & i2117) | (29360128 & i2117) | (i2117 & 234881024), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        modifier3 = modifier4;
                        function10 = function12;
                        function11 = function13;
                        shape2 = shape3;
                        j3 = j5;
                        j4 = j6;
                        dialogProperties2 = dialogProperties3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                                AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 196608;
                function8 = function5;
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        medium = shape;
                        if (composerStartRestartGroup.changed(medium)) {
                        }
                        i3 |= i19;
                    } else {
                        medium = shape;
                    }
                    i3 |= i19;
                } else {
                    medium = shape;
                }
                if ((i & 12582912) == 0) {
                    if ((i2 & 128) == 0) {
                        i17 = i3;
                        i11 = i18;
                        if (composerStartRestartGroup.changed(j)) {
                        }
                        i10 = i17 | i20;
                    } else {
                        i17 = i3;
                        i11 = i18;
                    }
                    i10 = i17 | i20;
                } else {
                    i10 = i3;
                    i11 = i18;
                }
                if ((i & 100663296) == 0) {
                    int i2118 = i10;
                    if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                        i16 = 33554432;
                    } else {
                        i16 = 33554432;
                    }
                    i10 = i2118 | i16;
                }
                i12 = i10;
                i13 = i2 & AESEncryption23.CIPHER_CHUNK;
                if (i13 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(dialogProperties)) {
                            i14 = 536870912;
                        } else {
                            i14 = 268435456;
                        }
                        i12 |= i14;
                    }
                    if ((i12 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                        shape2 = medium;
                        j3 = j;
                        j4 = j2;
                        dialogProperties2 = dialogProperties;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        } else {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                        }
                        int i2119 = (2147483646 & i15) >> 3;
                        composer2 = composerStartRestartGroup;
                        m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                                if (composer3.shouldExecute((i21110 & 3) != 2, i21110 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1167440211, i21110, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                    }
                                    float f = 8;
                                    Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                    final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                    final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer4, int i21111) {
                                            if (!composer4.shouldExecute((i21111 & 3) != 2, i21111 & 1)) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-563890224, i21111, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                            }
                                            Function2<Composer, Integer, Unit> function16 = function14;
                                            if (function16 == null) {
                                                composer4.startReplaceGroup(-1324738946);
                                            } else {
                                                composer4.startReplaceGroup(1481287139);
                                                function16.invoke(composer4, 0);
                                            }
                                            composer4.endReplaceGroup();
                                            function15.invoke(composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer3, 54), composer3, 438);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i2119 & 7168) | (57344 & i2119) | (458752 & i2119) | (3670016 & i2119) | (29360128 & i2119) | (i2119 & 234881024), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        modifier3 = modifier4;
                        function10 = function12;
                        function11 = function13;
                        shape2 = shape3;
                        j3 = j5;
                        j4 = j6;
                        dialogProperties2 = dialogProperties3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                                AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i12 |= 805306368;
                if ((i12 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                    shape2 = medium;
                    j3 = j;
                    j4 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                    }
                    int i21110 = (2147483646 & i15) >> 3;
                    composer2 = composerStartRestartGroup;
                    m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i21111) {
                            if (composer3.shouldExecute((i21111 & 3) != 2, i21111 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1167440211, i21111, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                }
                                float f = 8;
                                Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer4, int i21112) {
                                        if (!composer4.shouldExecute((i21112 & 3) != 2, i21112 & 1)) {
                                            composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-563890224, i21112, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                        }
                                        Function2<Composer, Integer, Unit> function16 = function14;
                                        if (function16 == null) {
                                            composer4.startReplaceGroup(-1324738946);
                                        } else {
                                            composer4.startReplaceGroup(1481287139);
                                            function16.invoke(composer4, 0);
                                        }
                                        composer4.endReplaceGroup();
                                        function15.invoke(composer4, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer3, 54), composer3, 438);
                                composer3.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i21110 & 7168) | (57344 & i21110) | (458752 & i21110) | (3670016 & i21110) | (29360128 & i21110) | (i21110 & 234881024), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    modifier3 = modifier4;
                    function10 = function12;
                    function11 = function13;
                    shape2 = shape3;
                    j3 = j5;
                    j4 = j6;
                    dialogProperties2 = dialogProperties3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i21111) {
                            AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            function7 = function4;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    function8 = function5;
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        medium = shape;
                        if (composerStartRestartGroup.changed(medium)) {
                        }
                        i3 |= i19;
                    } else {
                        medium = shape;
                    }
                    i3 |= i19;
                } else {
                    medium = shape;
                }
                if ((i & 12582912) == 0) {
                    if ((i2 & 128) == 0) {
                        i17 = i3;
                        i11 = i18;
                        if (composerStartRestartGroup.changed(j)) {
                        }
                        i10 = i17 | i20;
                    } else {
                        i17 = i3;
                        i11 = i18;
                    }
                    i10 = i17 | i20;
                } else {
                    i10 = i3;
                    i11 = i18;
                }
                if ((i & 100663296) == 0) {
                    int i21111 = i10;
                    if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                        i16 = 33554432;
                    } else {
                        i16 = 33554432;
                    }
                    i10 = i21111 | i16;
                }
                i12 = i10;
                i13 = i2 & AESEncryption23.CIPHER_CHUNK;
                if (i13 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(dialogProperties)) {
                            i14 = 536870912;
                        } else {
                            i14 = 268435456;
                        }
                        i12 |= i14;
                    }
                    if ((i12 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                        shape2 = medium;
                        j3 = j;
                        j4 = j2;
                        dialogProperties2 = dialogProperties;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        } else {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                        }
                        int i21112 = (2147483646 & i15) >> 3;
                        composer2 = composerStartRestartGroup;
                        m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21113) {
                                if (composer3.shouldExecute((i21113 & 3) != 2, i21113 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1167440211, i21113, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                    }
                                    float f = 8;
                                    Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                    final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                    final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer4, int i21114) {
                                            if (!composer4.shouldExecute((i21114 & 3) != 2, i21114 & 1)) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-563890224, i21114, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                            }
                                            Function2<Composer, Integer, Unit> function16 = function14;
                                            if (function16 == null) {
                                                composer4.startReplaceGroup(-1324738946);
                                            } else {
                                                composer4.startReplaceGroup(1481287139);
                                                function16.invoke(composer4, 0);
                                            }
                                            composer4.endReplaceGroup();
                                            function15.invoke(composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer3, 54), composer3, 438);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i21112 & 7168) | (57344 & i21112) | (458752 & i21112) | (3670016 & i21112) | (29360128 & i21112) | (i21112 & 234881024), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        modifier3 = modifier4;
                        function10 = function12;
                        function11 = function13;
                        shape2 = shape3;
                        j3 = j5;
                        j4 = j6;
                        dialogProperties2 = dialogProperties3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21113) {
                                AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i12 |= 805306368;
                if ((i12 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                    shape2 = medium;
                    j3 = j;
                    j4 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                    }
                    int i21113 = (2147483646 & i15) >> 3;
                    composer2 = composerStartRestartGroup;
                    m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                            if (composer3.shouldExecute((i21114 & 3) != 2, i21114 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1167440211, i21114, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                }
                                float f = 8;
                                Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer4, int i21115) {
                                        if (!composer4.shouldExecute((i21115 & 3) != 2, i21115 & 1)) {
                                            composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-563890224, i21115, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                        }
                                        Function2<Composer, Integer, Unit> function16 = function14;
                                        if (function16 == null) {
                                            composer4.startReplaceGroup(-1324738946);
                                        } else {
                                            composer4.startReplaceGroup(1481287139);
                                            function16.invoke(composer4, 0);
                                        }
                                        composer4.endReplaceGroup();
                                        function15.invoke(composer4, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer3, 54), composer3, 438);
                                composer3.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i21113 & 7168) | (57344 & i21113) | (458752 & i21113) | (3670016 & i21113) | (29360128 & i21113) | (i21113 & 234881024), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    modifier3 = modifier4;
                    function10 = function12;
                    function11 = function13;
                    shape2 = shape3;
                    j3 = j5;
                    j4 = j6;
                    dialogProperties2 = dialogProperties3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                            AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 196608;
            function8 = function5;
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    medium = shape;
                    if (composerStartRestartGroup.changed(medium)) {
                    }
                    i3 |= i19;
                } else {
                    medium = shape;
                }
                i3 |= i19;
            } else {
                medium = shape;
            }
            if ((i & 12582912) == 0) {
                if ((i2 & 128) == 0) {
                    i17 = i3;
                    i11 = i18;
                    if (composerStartRestartGroup.changed(j)) {
                    }
                    i10 = i17 | i20;
                } else {
                    i17 = i3;
                    i11 = i18;
                }
                i10 = i17 | i20;
            } else {
                i10 = i3;
                i11 = i18;
            }
            if ((i & 100663296) == 0) {
                int i21114 = i10;
                if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                    i16 = 33554432;
                } else {
                    i16 = 33554432;
                }
                i10 = i21114 | i16;
            }
            i12 = i10;
            i13 = i2 & AESEncryption23.CIPHER_CHUNK;
            if (i13 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(dialogProperties)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i12 |= i14;
                }
                if ((i12 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                    shape2 = medium;
                    j3 = j;
                    j4 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                    }
                    int i21115 = (2147483646 & i15) >> 3;
                    composer2 = composerStartRestartGroup;
                    m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                            if (composer3.shouldExecute((i21116 & 3) != 2, i21116 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1167440211, i21116, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                }
                                float f = 8;
                                Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer4, int i21117) {
                                        if (!composer4.shouldExecute((i21117 & 3) != 2, i21117 & 1)) {
                                            composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-563890224, i21117, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                        }
                                        Function2<Composer, Integer, Unit> function16 = function14;
                                        if (function16 == null) {
                                            composer4.startReplaceGroup(-1324738946);
                                        } else {
                                            composer4.startReplaceGroup(1481287139);
                                            function16.invoke(composer4, 0);
                                        }
                                        composer4.endReplaceGroup();
                                        function15.invoke(composer4, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer3, 54), composer3, 438);
                                composer3.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i21115 & 7168) | (57344 & i21115) | (458752 & i21115) | (3670016 & i21115) | (29360128 & i21115) | (i21115 & 234881024), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    modifier3 = modifier4;
                    function10 = function12;
                    function11 = function13;
                    shape2 = shape3;
                    j3 = j5;
                    j4 = j6;
                    dialogProperties2 = dialogProperties3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                            AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i12 |= 805306368;
            if ((i12 & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                function9 = function6;
                function10 = function7;
                function11 = function8;
                shape2 = medium;
                j3 = j;
                j4 = j2;
                dialogProperties2 = dialogProperties;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if (i6 != 0) {
                        function7 = null;
                    }
                    if (i8 != 0) {
                        function8 = null;
                    }
                    if ((i2 & 64) != 0) {
                        i12 &= -3670017;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 128) != 0) {
                        i12 &= -29360129;
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                        i12 &= -234881025;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i13 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                    j5 = jM731getSurface0d7_KjU;
                    function12 = function7;
                    i15 = i12;
                    j6 = jM745contentColorForek8zF_U;
                    modifier4 = modifier2;
                    function13 = function8;
                    shape3 = medium;
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if (i6 != 0) {
                        function7 = null;
                    }
                    if (i8 != 0) {
                        function8 = null;
                    }
                    if ((i2 & 64) != 0) {
                        i12 &= -3670017;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 128) != 0) {
                        i12 &= -29360129;
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                        i12 &= -234881025;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i13 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                    j5 = jM731getSurface0d7_KjU;
                    function12 = function7;
                    i15 = i12;
                    j6 = jM745contentColorForek8zF_U;
                    modifier4 = modifier2;
                    function13 = function8;
                    shape3 = medium;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                }
                int i21116 = (2147483646 & i15) >> 3;
                composer2 = composerStartRestartGroup;
                m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i21117) {
                        if (composer3.shouldExecute((i21117 & 3) != 2, i21117 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1167440211, i21117, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                            }
                            float f = 8;
                            Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                            final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                            final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer4, int i21118) {
                                    if (!composer4.shouldExecute((i21118 & 3) != 2, i21118 & 1)) {
                                        composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-563890224, i21118, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                    }
                                    Function2<Composer, Integer, Unit> function16 = function14;
                                    if (function16 == null) {
                                        composer4.startReplaceGroup(-1324738946);
                                    } else {
                                        composer4.startReplaceGroup(1481287139);
                                        function16.invoke(composer4, 0);
                                    }
                                    composer4.endReplaceGroup();
                                    function15.invoke(composer4, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 438);
                            composer3.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i21116 & 7168) | (57344 & i21116) | (458752 & i21116) | (3670016 & i21116) | (29360128 & i21116) | (i21116 & 234881024), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function9 = function6;
                modifier3 = modifier4;
                function10 = function12;
                function11 = function13;
                shape2 = shape3;
                j3 = j5;
                j4 = j6;
                dialogProperties2 = dialogProperties3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i21117) {
                        AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        function6 = function3;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                function7 = function4;
                if (composerStartRestartGroup.changedInstance(function7)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    function8 = function5;
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        medium = shape;
                        if (composerStartRestartGroup.changed(medium)) {
                        }
                        i3 |= i19;
                    } else {
                        medium = shape;
                    }
                    i3 |= i19;
                } else {
                    medium = shape;
                }
                if ((i & 12582912) == 0) {
                    if ((i2 & 128) == 0) {
                        i17 = i3;
                        i11 = i18;
                        if (composerStartRestartGroup.changed(j)) {
                        }
                        i10 = i17 | i20;
                    } else {
                        i17 = i3;
                        i11 = i18;
                    }
                    i10 = i17 | i20;
                } else {
                    i10 = i3;
                    i11 = i18;
                }
                if ((i & 100663296) == 0) {
                    int i21117 = i10;
                    if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                        i16 = 33554432;
                    } else {
                        i16 = 33554432;
                    }
                    i10 = i21117 | i16;
                }
                i12 = i10;
                i13 = i2 & AESEncryption23.CIPHER_CHUNK;
                if (i13 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changed(dialogProperties)) {
                            i14 = 536870912;
                        } else {
                            i14 = 268435456;
                        }
                        i12 |= i14;
                    }
                    if ((i12 & 306783379) != 306783378) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        function9 = function6;
                        function10 = function7;
                        function11 = function8;
                        shape2 = medium;
                        j3 = j;
                        j4 = j2;
                        dialogProperties2 = dialogProperties;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        } else {
                            if (i11 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if (i6 != 0) {
                                function7 = null;
                            }
                            if (i8 != 0) {
                                function8 = null;
                            }
                            if ((i2 & 64) != 0) {
                                i12 &= -3670017;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 128) != 0) {
                                i12 &= -29360129;
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                                i12 &= -234881025;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i13 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                            j5 = jM731getSurface0d7_KjU;
                            function12 = function7;
                            i15 = i12;
                            j6 = jM745contentColorForek8zF_U;
                            modifier4 = modifier2;
                            function13 = function8;
                            shape3 = medium;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                        }
                        int i21118 = (2147483646 & i15) >> 3;
                        composer2 = composerStartRestartGroup;
                        m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21119) {
                                if (composer3.shouldExecute((i21119 & 3) != 2, i21119 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1167440211, i21119, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                    }
                                    float f = 8;
                                    Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                    final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                    final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                    CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                    ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                    Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                    Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                    Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                    if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                        composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            invoke((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer4, int i211110) {
                                            if (!composer4.shouldExecute((i211110 & 3) != 2, i211110 & 1)) {
                                                composer4.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-563890224, i211110, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                            }
                                            Function2<Composer, Integer, Unit> function16 = function14;
                                            if (function16 == null) {
                                                composer4.startReplaceGroup(-1324738946);
                                            } else {
                                                composer4.startReplaceGroup(1481287139);
                                                function16.invoke(composer4, 0);
                                            }
                                            composer4.endReplaceGroup();
                                            function15.invoke(composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composer3, 54), composer3, 438);
                                    composer3.endNode();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i21118 & 7168) | (57344 & i21118) | (458752 & i21118) | (3670016 & i21118) | (29360128 & i21118) | (i21118 & 234881024), 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function9 = function6;
                        modifier3 = modifier4;
                        function10 = function12;
                        function11 = function13;
                        shape2 = shape3;
                        j3 = j5;
                        j4 = j6;
                        dialogProperties2 = dialogProperties3;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i21119) {
                                AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i12 |= 805306368;
                if ((i12 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                    shape2 = medium;
                    j3 = j;
                    j4 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                    }
                    int i21119 = (2147483646 & i15) >> 3;
                    composer2 = composerStartRestartGroup;
                    m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                            if (composer3.shouldExecute((i211110 & 3) != 2, i211110 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1167440211, i211110, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                }
                                float f = 8;
                                Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer4, int i211111) {
                                        if (!composer4.shouldExecute((i211111 & 3) != 2, i211111 & 1)) {
                                            composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-563890224, i211111, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                        }
                                        Function2<Composer, Integer, Unit> function16 = function14;
                                        if (function16 == null) {
                                            composer4.startReplaceGroup(-1324738946);
                                        } else {
                                            composer4.startReplaceGroup(1481287139);
                                            function16.invoke(composer4, 0);
                                        }
                                        composer4.endReplaceGroup();
                                        function15.invoke(composer4, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer3, 54), composer3, 438);
                                composer3.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i21119 & 7168) | (57344 & i21119) | (458752 & i21119) | (3670016 & i21119) | (29360128 & i21119) | (i21119 & 234881024), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    modifier3 = modifier4;
                    function10 = function12;
                    function11 = function13;
                    shape2 = shape3;
                    j3 = j5;
                    j4 = j6;
                    dialogProperties2 = dialogProperties3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                            AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 196608;
            function8 = function5;
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    medium = shape;
                    if (composerStartRestartGroup.changed(medium)) {
                    }
                    i3 |= i19;
                } else {
                    medium = shape;
                }
                i3 |= i19;
            } else {
                medium = shape;
            }
            if ((i & 12582912) == 0) {
                if ((i2 & 128) == 0) {
                    i17 = i3;
                    i11 = i18;
                    if (composerStartRestartGroup.changed(j)) {
                    }
                    i10 = i17 | i20;
                } else {
                    i17 = i3;
                    i11 = i18;
                }
                i10 = i17 | i20;
            } else {
                i10 = i3;
                i11 = i18;
            }
            if ((i & 100663296) == 0) {
                int i211110 = i10;
                if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                    i16 = 33554432;
                } else {
                    i16 = 33554432;
                }
                i10 = i211110 | i16;
            }
            i12 = i10;
            i13 = i2 & AESEncryption23.CIPHER_CHUNK;
            if (i13 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(dialogProperties)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i12 |= i14;
                }
                if ((i12 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                    shape2 = medium;
                    j3 = j;
                    j4 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                    }
                    int i211111 = (2147483646 & i15) >> 3;
                    composer2 = composerStartRestartGroup;
                    m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                            if (composer3.shouldExecute((i211112 & 3) != 2, i211112 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1167440211, i211112, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                }
                                float f = 8;
                                Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer4, int i211113) {
                                        if (!composer4.shouldExecute((i211113 & 3) != 2, i211113 & 1)) {
                                            composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-563890224, i211113, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                        }
                                        Function2<Composer, Integer, Unit> function16 = function14;
                                        if (function16 == null) {
                                            composer4.startReplaceGroup(-1324738946);
                                        } else {
                                            composer4.startReplaceGroup(1481287139);
                                            function16.invoke(composer4, 0);
                                        }
                                        composer4.endReplaceGroup();
                                        function15.invoke(composer4, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer3, 54), composer3, 438);
                                composer3.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i211111 & 7168) | (57344 & i211111) | (458752 & i211111) | (3670016 & i211111) | (29360128 & i211111) | (i211111 & 234881024), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    modifier3 = modifier4;
                    function10 = function12;
                    function11 = function13;
                    shape2 = shape3;
                    j3 = j5;
                    j4 = j6;
                    dialogProperties2 = dialogProperties3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                            AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i12 |= 805306368;
            if ((i12 & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                function9 = function6;
                function10 = function7;
                function11 = function8;
                shape2 = medium;
                j3 = j;
                j4 = j2;
                dialogProperties2 = dialogProperties;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if (i6 != 0) {
                        function7 = null;
                    }
                    if (i8 != 0) {
                        function8 = null;
                    }
                    if ((i2 & 64) != 0) {
                        i12 &= -3670017;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 128) != 0) {
                        i12 &= -29360129;
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                        i12 &= -234881025;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i13 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                    j5 = jM731getSurface0d7_KjU;
                    function12 = function7;
                    i15 = i12;
                    j6 = jM745contentColorForek8zF_U;
                    modifier4 = modifier2;
                    function13 = function8;
                    shape3 = medium;
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if (i6 != 0) {
                        function7 = null;
                    }
                    if (i8 != 0) {
                        function8 = null;
                    }
                    if ((i2 & 64) != 0) {
                        i12 &= -3670017;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 128) != 0) {
                        i12 &= -29360129;
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                        i12 &= -234881025;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i13 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                    j5 = jM731getSurface0d7_KjU;
                    function12 = function7;
                    i15 = i12;
                    j6 = jM745contentColorForek8zF_U;
                    modifier4 = modifier2;
                    function13 = function8;
                    shape3 = medium;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                }
                int i211112 = (2147483646 & i15) >> 3;
                composer2 = composerStartRestartGroup;
                m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i211113) {
                        if (composer3.shouldExecute((i211113 & 3) != 2, i211113 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1167440211, i211113, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                            }
                            float f = 8;
                            Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                            final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                            final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer4, int i211114) {
                                    if (!composer4.shouldExecute((i211114 & 3) != 2, i211114 & 1)) {
                                        composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-563890224, i211114, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                    }
                                    Function2<Composer, Integer, Unit> function16 = function14;
                                    if (function16 == null) {
                                        composer4.startReplaceGroup(-1324738946);
                                    } else {
                                        composer4.startReplaceGroup(1481287139);
                                        function16.invoke(composer4, 0);
                                    }
                                    composer4.endReplaceGroup();
                                    function15.invoke(composer4, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 438);
                            composer3.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i211112 & 7168) | (57344 & i211112) | (458752 & i211112) | (3670016 & i211112) | (29360128 & i211112) | (i211112 & 234881024), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function9 = function6;
                modifier3 = modifier4;
                function10 = function12;
                function11 = function13;
                shape2 = shape3;
                j3 = j5;
                j4 = j6;
                dialogProperties2 = dialogProperties3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i211113) {
                        AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 24576;
        function7 = function4;
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                function8 = function5;
                if (composerStartRestartGroup.changedInstance(function8)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    medium = shape;
                    if (composerStartRestartGroup.changed(medium)) {
                    }
                    i3 |= i19;
                } else {
                    medium = shape;
                }
                i3 |= i19;
            } else {
                medium = shape;
            }
            if ((i & 12582912) == 0) {
                if ((i2 & 128) == 0) {
                    i17 = i3;
                    i11 = i18;
                    if (composerStartRestartGroup.changed(j)) {
                    }
                    i10 = i17 | i20;
                } else {
                    i17 = i3;
                    i11 = i18;
                }
                i10 = i17 | i20;
            } else {
                i10 = i3;
                i11 = i18;
            }
            if ((i & 100663296) == 0) {
                int i211113 = i10;
                if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                    i16 = 33554432;
                } else {
                    i16 = 33554432;
                }
                i10 = i211113 | i16;
            }
            i12 = i10;
            i13 = i2 & AESEncryption23.CIPHER_CHUNK;
            if (i13 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(dialogProperties)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i12 |= i14;
                }
                if ((i12 & 306783379) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function9 = function6;
                    function10 = function7;
                    function11 = function8;
                    shape2 = medium;
                    j3 = j;
                    j4 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    } else {
                        if (i11 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if (i6 != 0) {
                            function7 = null;
                        }
                        if (i8 != 0) {
                            function8 = null;
                        }
                        if ((i2 & 64) != 0) {
                            i12 &= -3670017;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 128) != 0) {
                            i12 &= -29360129;
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                            i12 &= -234881025;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i13 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                        j5 = jM731getSurface0d7_KjU;
                        function12 = function7;
                        i15 = i12;
                        j6 = jM745contentColorForek8zF_U;
                        modifier4 = modifier2;
                        function13 = function8;
                        shape3 = medium;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                    }
                    int i211114 = (2147483646 & i15) >> 3;
                    composer2 = composerStartRestartGroup;
                    m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i211115) {
                            if (composer3.shouldExecute((i211115 & 3) != 2, i211115 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1167440211, i211115, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                                }
                                float f = 8;
                                Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                                final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                                final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                                CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                                Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                                Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                                if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                    composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer4, int i211116) {
                                        if (!composer4.shouldExecute((i211116 & 3) != 2, i211116 & 1)) {
                                            composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-563890224, i211116, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                        }
                                        Function2<Composer, Integer, Unit> function16 = function14;
                                        if (function16 == null) {
                                            composer4.startReplaceGroup(-1324738946);
                                        } else {
                                            composer4.startReplaceGroup(1481287139);
                                            function16.invoke(composer4, 0);
                                        }
                                        composer4.endReplaceGroup();
                                        function15.invoke(composer4, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composer3, 54), composer3, 438);
                                composer3.endNode();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i211114 & 7168) | (57344 & i211114) | (458752 & i211114) | (3670016 & i211114) | (29360128 & i211114) | (i211114 & 234881024), 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function9 = function6;
                    modifier3 = modifier4;
                    function10 = function12;
                    function11 = function13;
                    shape2 = shape3;
                    j3 = j5;
                    j4 = j6;
                    dialogProperties2 = dialogProperties3;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i211115) {
                            AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i12 |= 805306368;
            if ((i12 & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                function9 = function6;
                function10 = function7;
                function11 = function8;
                shape2 = medium;
                j3 = j;
                j4 = j2;
                dialogProperties2 = dialogProperties;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if (i6 != 0) {
                        function7 = null;
                    }
                    if (i8 != 0) {
                        function8 = null;
                    }
                    if ((i2 & 64) != 0) {
                        i12 &= -3670017;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 128) != 0) {
                        i12 &= -29360129;
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                        i12 &= -234881025;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i13 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                    j5 = jM731getSurface0d7_KjU;
                    function12 = function7;
                    i15 = i12;
                    j6 = jM745contentColorForek8zF_U;
                    modifier4 = modifier2;
                    function13 = function8;
                    shape3 = medium;
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if (i6 != 0) {
                        function7 = null;
                    }
                    if (i8 != 0) {
                        function8 = null;
                    }
                    if ((i2 & 64) != 0) {
                        i12 &= -3670017;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 128) != 0) {
                        i12 &= -29360129;
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                        i12 &= -234881025;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i13 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                    j5 = jM731getSurface0d7_KjU;
                    function12 = function7;
                    i15 = i12;
                    j6 = jM745contentColorForek8zF_U;
                    modifier4 = modifier2;
                    function13 = function8;
                    shape3 = medium;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                }
                int i211115 = (2147483646 & i15) >> 3;
                composer2 = composerStartRestartGroup;
                m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                        if (composer3.shouldExecute((i211116 & 3) != 2, i211116 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1167440211, i211116, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                            }
                            float f = 8;
                            Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                            final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                            final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer4, int i211117) {
                                    if (!composer4.shouldExecute((i211117 & 3) != 2, i211117 & 1)) {
                                        composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-563890224, i211117, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                    }
                                    Function2<Composer, Integer, Unit> function16 = function14;
                                    if (function16 == null) {
                                        composer4.startReplaceGroup(-1324738946);
                                    } else {
                                        composer4.startReplaceGroup(1481287139);
                                        function16.invoke(composer4, 0);
                                    }
                                    composer4.endReplaceGroup();
                                    function15.invoke(composer4, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 438);
                            composer3.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i211115 & 7168) | (57344 & i211115) | (458752 & i211115) | (3670016 & i211115) | (29360128 & i211115) | (i211115 & 234881024), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function9 = function6;
                modifier3 = modifier4;
                function10 = function12;
                function11 = function13;
                shape2 = shape3;
                j3 = j5;
                j4 = j6;
                dialogProperties2 = dialogProperties3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                        AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 196608;
        function8 = function5;
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                medium = shape;
                if (composerStartRestartGroup.changed(medium)) {
                }
                i3 |= i19;
            } else {
                medium = shape;
            }
            i3 |= i19;
        } else {
            medium = shape;
        }
        if ((i & 12582912) == 0) {
            if ((i2 & 128) == 0) {
                i17 = i3;
                i11 = i18;
                if (composerStartRestartGroup.changed(j)) {
                }
                i10 = i17 | i20;
            } else {
                i17 = i3;
                i11 = i18;
            }
            i10 = i17 | i20;
        } else {
            i10 = i3;
            i11 = i18;
        }
        if ((i & 100663296) == 0) {
            int i211116 = i10;
            if ((i2 & KeyResolver23.KEY_LENGTH) == 0) {
                i16 = 33554432;
            } else {
                i16 = 33554432;
            }
            i10 = i211116 | i16;
        }
        i12 = i10;
        i13 = i2 & AESEncryption23.CIPHER_CHUNK;
        if (i13 != 0) {
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changed(dialogProperties)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i12 |= i14;
            }
            if ((i12 & 306783379) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                function9 = function6;
                function10 = function7;
                function11 = function8;
                shape2 = medium;
                j3 = j;
                j4 = j2;
                dialogProperties2 = dialogProperties;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if (i6 != 0) {
                        function7 = null;
                    }
                    if (i8 != 0) {
                        function8 = null;
                    }
                    if ((i2 & 64) != 0) {
                        i12 &= -3670017;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 128) != 0) {
                        i12 &= -29360129;
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                        i12 &= -234881025;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i13 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                    j5 = jM731getSurface0d7_KjU;
                    function12 = function7;
                    i15 = i12;
                    j6 = jM745contentColorForek8zF_U;
                    modifier4 = modifier2;
                    function13 = function8;
                    shape3 = medium;
                } else {
                    if (i11 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if (i6 != 0) {
                        function7 = null;
                    }
                    if (i8 != 0) {
                        function8 = null;
                    }
                    if ((i2 & 64) != 0) {
                        i12 &= -3670017;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 128) != 0) {
                        i12 &= -29360129;
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                        i12 &= -234881025;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i13 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                    j5 = jM731getSurface0d7_KjU;
                    function12 = function7;
                    i15 = i12;
                    j6 = jM745contentColorForek8zF_U;
                    modifier4 = modifier2;
                    function13 = function8;
                    shape3 = medium;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
                }
                int i211117 = (2147483646 & i15) >> 3;
                composer2 = composerStartRestartGroup;
                m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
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
                        if (composer3.shouldExecute((i211118 & 3) != 2, i211118 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1167440211, i211118, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                            }
                            float f = 8;
                            Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                            final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                            final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                            Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                            Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                            Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                            if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer4, int i211119) {
                                    if (!composer4.shouldExecute((i211119 & 3) != 2, i211119 & 1)) {
                                        composer4.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-563890224, i211119, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                    }
                                    Function2<Composer, Integer, Unit> function16 = function14;
                                    if (function16 == null) {
                                        composer4.startReplaceGroup(-1324738946);
                                    } else {
                                        composer4.startReplaceGroup(1481287139);
                                        function16.invoke(composer4, 0);
                                    }
                                    composer4.endReplaceGroup();
                                    function15.invoke(composer4, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composer3, 54), composer3, 438);
                            composer3.endNode();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i211117 & 7168) | (57344 & i211117) | (458752 & i211117) | (3670016 & i211117) | (29360128 & i211117) | (i211117 & 234881024), 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function9 = function6;
                modifier3 = modifier4;
                function10 = function12;
                function11 = function13;
                shape2 = shape3;
                j3 = j5;
                j4 = j6;
                dialogProperties2 = dialogProperties3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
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
                        AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i12 |= 805306368;
        if ((i12 & 306783379) != 306783378) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i12 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
            function9 = function6;
            function10 = function7;
            function11 = function8;
            shape2 = medium;
            j3 = j;
            j4 = j2;
            dialogProperties2 = dialogProperties;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    function6 = null;
                }
                if (i6 != 0) {
                    function7 = null;
                }
                if (i8 != 0) {
                    function8 = null;
                }
                if ((i2 & 64) != 0) {
                    i12 &= -3670017;
                    medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                }
                if ((i2 & 128) != 0) {
                    i12 &= -29360129;
                    jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                } else {
                    jM731getSurface0d7_KjU = j;
                }
                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                    i12 &= -234881025;
                } else {
                    jM745contentColorForek8zF_U = j2;
                }
                if (i13 != 0) {
                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties3 = dialogProperties;
                }
                j5 = jM731getSurface0d7_KjU;
                function12 = function7;
                i15 = i12;
                j6 = jM745contentColorForek8zF_U;
                modifier4 = modifier2;
                function13 = function8;
                shape3 = medium;
            } else {
                if (i11 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    function6 = null;
                }
                if (i6 != 0) {
                    function7 = null;
                }
                if (i8 != 0) {
                    function8 = null;
                }
                if ((i2 & 64) != 0) {
                    i12 &= -3670017;
                    medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                }
                if ((i2 & 128) != 0) {
                    i12 &= -29360129;
                    jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                } else {
                    jM731getSurface0d7_KjU = j;
                }
                if ((i2 & KeyResolver23.KEY_LENGTH) != 0) {
                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i12 >> 21) & 14);
                    i12 &= -234881025;
                } else {
                    jM745contentColorForek8zF_U = j2;
                }
                if (i13 != 0) {
                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties3 = dialogProperties;
                }
                j5 = jM731getSurface0d7_KjU;
                function12 = function7;
                i15 = i12;
                j6 = jM745contentColorForek8zF_U;
                modifier4 = modifier2;
                function13 = function8;
                shape3 = medium;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-606536823, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:41)");
            }
            int i211118 = (2147483646 & i15) >> 3;
            composer2 = composerStartRestartGroup;
            m710AlertDialogwqdebIU(function1, ComposableLambdaKt.rememberComposableLambda(1167440211, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i211119) {
                    if (composer3.shouldExecute((i211119 & 3) != 2, i211119 & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1167440211, i211119, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:153)");
                        }
                        float f = 8;
                        Modifier modifierM346paddingVpY3zN4 = PaddingKt.m346paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(2));
                        final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                        final Function2<? super Composer, ? super Integer, Unit> function15 = function2;
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
                        CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierM346paddingVpY3zN4);
                        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                        Function0<ComposeUiNode> constructor = companion.getConstructor();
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
                        Updater.m1161setimpl(composerM1160constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, companion.getSetMeasurePolicy());
                        Updater.m1161setimpl(composerM1160constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
                        if (composerM1160constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1160constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                            composerM1160constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                            composerM1160constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        Updater.m1161setimpl(composerM1160constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        AlertDialogKt.m704AlertDialogFlowRowixp7dh8(Dp.m2752constructorimpl(f), Dp.m2752constructorimpl(12), ComposableLambdaKt.rememberComposableLambda(-563890224, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer4, int i2111110) {
                                if (!composer4.shouldExecute((i2111110 & 3) != 2, i2111110 & 1)) {
                                    composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-563890224, i2111110, -1, "androidx.compose.material.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:155)");
                                }
                                Function2<Composer, Integer, Unit> function16 = function14;
                                if (function16 == null) {
                                    composer4.startReplaceGroup(-1324738946);
                                } else {
                                    composer4.startReplaceGroup(1481287139);
                                    function16.invoke(composer4, 0);
                                }
                                composer4.endReplaceGroup();
                                function15.invoke(composer4, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer3, 54), composer3, 438);
                        composer3.endNode();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer3.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54), modifier4, function12, function13, shape3, j5, j6, dialogProperties3, composer2, (i15 & 896) | (i15 & 14) | 48 | (i211118 & 7168) | (57344 & i211118) | (458752 & i211118) | (3670016 & i211118) | (29360128 & i211118) | (i211118 & 234881024), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function9 = function6;
            modifier3 = modifier4;
            function10 = function12;
            function11 = function13;
            shape2 = shape3;
            j3 = j5;
            j4 = j6;
            dialogProperties2 = dialogProperties3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i211119) {
                    AndroidAlertDialog_androidKt.m709AlertDialog6oU6zVQ(function0, function2, modifier3, function9, function10, function11, shape2, j3, j4, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x012a  */
    /* JADX WARN: Code duplicated, block: B:103:0x012c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0135  */
    /* JADX WARN: Code duplicated, block: B:108:0x0145  */
    /* JADX WARN: Code duplicated, block: B:121:0x0163 A[PHI: r6 r8 r10 r11 r14 r18 r19
  0x0163: PHI (r6v9 androidx.compose.ui.Modifier) = (r6v5 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier) binds: [B:140:0x01a9, B:120:0x0161] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r8v7 kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>) = 
  (r8v4 kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>)
  (r8v2 kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>)
 binds: [B:140:0x01a9, B:120:0x0161] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r10v6 kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>) = 
  (r10v3 kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>)
  (r10v2 kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>)
 binds: [B:140:0x01a9, B:120:0x0161] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r11v14 androidx.compose.ui.graphics.Shape) = (r11v10 androidx.compose.ui.graphics.Shape), (r11v7 androidx.compose.ui.graphics.Shape) binds: [B:140:0x01a9, B:120:0x0161] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r14v9 long) = (r14v6 long), (r14v3 long) binds: [B:140:0x01a9, B:120:0x0161] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r18v14 int) = (r18v9 int), (r18v17 int) binds: [B:140:0x01a9, B:120:0x0161] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r19v6 long) = (r19v3 long), (r19v7 long) binds: [B:140:0x01a9, B:120:0x0161] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:123:0x0168 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x016a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0170  */
    /* JADX WARN: Code duplicated, block: B:129:0x0173  */
    /* JADX WARN: Code duplicated, block: B:132:0x0179  */
    /* JADX WARN: Code duplicated, block: B:135:0x018a  */
    /* JADX WARN: Code duplicated, block: B:138:0x019a  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:144:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:147:0x021c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0228  */
    /* JADX WARN: Code duplicated, block: B:153:0x023a  */
    /* JADX WARN: Code duplicated, block: B:155:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00de  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x0103  */
    /* JADX WARN: Code duplicated, block: B:94:0x0107  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    /* JADX WARN: Code duplicated, block: B:97:0x0114  */
    /* JADX WARN: Code duplicated, block: B:99:0x0119  */
    /* JADX INFO: renamed from: AlertDialog-wqdebIU, reason: not valid java name */
    public static final void m710AlertDialogwqdebIU(final Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> function2, Modifier modifier, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, Shape shape, long j, long j2, DialogProperties dialogProperties, Composer composer, final int i, final int i2) {
        int i3;
        Function2<? super Composer, ? super Integer, Unit> function5;
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        Function2<? super Composer, ? super Integer, Unit> function6;
        int i7;
        int i8;
        Function2<? super Composer, ? super Integer, Unit> function7;
        int i9;
        Shape medium;
        long jM731getSurface0d7_KjU;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        final Function2<? super Composer, ? super Integer, Unit> function8;
        final Shape shape2;
        final long j3;
        final DialogProperties dialogProperties2;
        final Function2<? super Composer, ? super Integer, Unit> function9;
        final long j4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long jM745contentColorForek8zF_U;
        DialogProperties dialogProperties3;
        int i15;
        int i16;
        Composer composerStartRestartGroup = composer.startRestartGroup(1035523925);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) == 0) {
            if ((i & 48) == 0) {
                function5 = function2;
                i3 |= composerStartRestartGroup.changedInstance(function5) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    modifier2 = modifier;
                    if (composerStartRestartGroup.changed(modifier2)) {
                        i5 = KeyResolver23.KEY_LENGTH;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        function6 = function3;
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            function7 = function4;
                            if (composerStartRestartGroup.changedInstance(function7)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        if ((196608 & i) == 0) {
                            if ((i2 & 32) == 0) {
                                medium = shape;
                                int i17 = composerStartRestartGroup.changed(medium) ? 131072 : 65536;
                                i3 |= i17;
                            } else {
                                medium = shape;
                            }
                            i3 |= i17;
                        } else {
                            medium = shape;
                        }
                        if ((1572864 & i) == 0) {
                            if ((i2 & 64) == 0) {
                                jM731getSurface0d7_KjU = j;
                                int i18 = composerStartRestartGroup.changed(jM731getSurface0d7_KjU) ? 1048576 : 524288;
                                i3 |= i18;
                            } else {
                                jM731getSurface0d7_KjU = j;
                            }
                            i3 |= i18;
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        if ((i & 12582912) == 0) {
                            int i19 = i3;
                            if ((i2 & 128) == 0 || !composerStartRestartGroup.changed(j2)) {
                                i16 = 4194304;
                            } else {
                                i16 = 8388608;
                            }
                            i10 = i19 | i16;
                        } else {
                            i10 = i3;
                        }
                        i11 = i10;
                        i12 = i2 & KeyResolver23.KEY_LENGTH;
                        if (i12 != 0) {
                            i13 = i11 | 100663296;
                        } else if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(dialogProperties)) {
                                i14 = 67108864;
                            } else {
                                i14 = 33554432;
                            }
                            i13 = i11 | i14;
                        } else {
                            i13 = i11;
                        }
                        if ((i13 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            modifier3 = modifier2;
                            function8 = function7;
                            shape2 = medium;
                            j3 = j2;
                            dialogProperties2 = dialogProperties;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i2 & 32) != 0) {
                                    i13 &= -458753;
                                }
                                if ((i2 & 64) != 0) {
                                    i13 &= -3670017;
                                }
                                if ((i2 & 128) != 0) {
                                    i13 &= -29360129;
                                }
                                jM745contentColorForek8zF_U = j2;
                            } else {
                                if (i4 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i6 != 0) {
                                    function6 = null;
                                }
                                if (i8 != 0) {
                                    function7 = null;
                                }
                                if ((i2 & 32) != 0) {
                                    i13 &= -458753;
                                    medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                                }
                                if ((i2 & 64) != 0) {
                                    jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                    i13 &= -3670017;
                                }
                                if ((i2 & 128) != 0) {
                                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                                    i13 &= -29360129;
                                } else {
                                    jM745contentColorForek8zF_U = j2;
                                }
                                if (i12 != 0) {
                                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                                }
                                i15 = i13;
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                                }
                                final Function2<? super Composer, ? super Integer, Unit> function10 = function5;
                                final Modifier modifier4 = modifier2;
                                final Function2<? super Composer, ? super Integer, Unit> function11 = function6;
                                final Function2<? super Composer, ? super Integer, Unit> function12 = function7;
                                final Shape shape3 = medium;
                                final long j5 = jM731getSurface0d7_KjU;
                                final long j6 = jM745contentColorForek8zF_U;
                                DialogProperties dialogProperties4 = dialogProperties3;
                                AndroidDialog_androidKt.Dialog(function0, dialogProperties4, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        invoke((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i20) {
                                        if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                                            }
                                            AlertDialogKt.m703AlertDialogContentWMdw5o4(function10, modifier4, function11, function12, shape3, j5, j6, composer3, 0, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                                composer2 = composerStartRestartGroup;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                modifier3 = modifier2;
                                function8 = function7;
                                shape2 = medium;
                                j3 = jM745contentColorForek8zF_U;
                                dialogProperties2 = dialogProperties4;
                            }
                            dialogProperties3 = dialogProperties;
                            i15 = i13;
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                            }
                            final Function2<? super Composer, ? super Integer, Unit> function13 = function5;
                            final Modifier modifier5 = modifier2;
                            final Function2<? super Composer, ? super Integer, Unit> function14 = function6;
                            final Function2<? super Composer, ? super Integer, Unit> function15 = function7;
                            final Shape shape4 = medium;
                            final long j7 = jM731getSurface0d7_KjU;
                            final long j8 = jM745contentColorForek8zF_U;
                            DialogProperties dialogProperties5 = dialogProperties3;
                            AndroidDialog_androidKt.Dialog(function0, dialogProperties5, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i20) {
                                    if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                                        }
                                        AlertDialogKt.m703AlertDialogContentWMdw5o4(function13, modifier5, function14, function15, shape4, j7, j8, composer3, 0, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                            composer2 = composerStartRestartGroup;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier2;
                            function8 = function7;
                            shape2 = medium;
                            j3 = jM745contentColorForek8zF_U;
                            dialogProperties2 = dialogProperties5;
                        }
                        function9 = function6;
                        j4 = jM731getSurface0d7_KjU;
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    invoke((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i20) {
                                    AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    function7 = function4;
                    if ((196608 & i) == 0) {
                        if ((i2 & 32) == 0) {
                            medium = shape;
                            if (composerStartRestartGroup.changed(medium)) {
                            }
                            i3 |= i17;
                        } else {
                            medium = shape;
                        }
                        i3 |= i17;
                    } else {
                        medium = shape;
                    }
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            jM731getSurface0d7_KjU = j;
                            if (composerStartRestartGroup.changed(jM731getSurface0d7_KjU)) {
                            }
                            i3 |= i18;
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        i3 |= i18;
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    if ((i & 12582912) == 0) {
                        int i110 = i3;
                        if ((i2 & 128) == 0) {
                            i16 = 4194304;
                        } else {
                            i16 = 4194304;
                        }
                        i10 = i110 | i16;
                    } else {
                        i10 = i3;
                    }
                    i11 = i10;
                    i12 = i2 & KeyResolver23.KEY_LENGTH;
                    if (i12 != 0) {
                        i13 = i11 | 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(dialogProperties)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i13 = i11 | i14;
                    } else {
                        i13 = i11;
                    }
                    if ((i13 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        function8 = function7;
                        shape2 = medium;
                        j3 = j2;
                        dialogProperties2 = dialogProperties;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) == 0) {
                            if (i4 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if ((i2 & 32) != 0) {
                                i13 &= -458753;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 64) != 0) {
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                i13 &= -3670017;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i12 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                        } else {
                            if (i4 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if ((i2 & 32) != 0) {
                                i13 &= -458753;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 64) != 0) {
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                i13 &= -3670017;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i12 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                        }
                        i15 = i13;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function16 = function5;
                        final Modifier modifier6 = modifier2;
                        final Function2<? super Composer, ? super Integer, Unit> function17 = function6;
                        final Function2<? super Composer, ? super Integer, Unit> function18 = function7;
                        final Shape shape5 = medium;
                        final long j9 = jM731getSurface0d7_KjU;
                        final long j10 = jM745contentColorForek8zF_U;
                        DialogProperties dialogProperties6 = dialogProperties3;
                        AndroidDialog_androidKt.Dialog(function0, dialogProperties6, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i20) {
                                if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                                    }
                                    AlertDialogKt.m703AlertDialogContentWMdw5o4(function16, modifier6, function17, function18, shape5, j9, j10, composer3, 0, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                        composer2 = composerStartRestartGroup;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function8 = function7;
                        shape2 = medium;
                        j3 = jM745contentColorForek8zF_U;
                        dialogProperties2 = dialogProperties6;
                    }
                    function9 = function6;
                    j4 = jM731getSurface0d7_KjU;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i20) {
                                AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 3072;
                function6 = function3;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function7 = function4;
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((196608 & i) == 0) {
                        if ((i2 & 32) == 0) {
                            medium = shape;
                            if (composerStartRestartGroup.changed(medium)) {
                            }
                            i3 |= i17;
                        } else {
                            medium = shape;
                        }
                        i3 |= i17;
                    } else {
                        medium = shape;
                    }
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            jM731getSurface0d7_KjU = j;
                            if (composerStartRestartGroup.changed(jM731getSurface0d7_KjU)) {
                            }
                            i3 |= i18;
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        i3 |= i18;
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    if ((i & 12582912) == 0) {
                        int i111 = i3;
                        if ((i2 & 128) == 0) {
                            i16 = 4194304;
                        } else {
                            i16 = 4194304;
                        }
                        i10 = i111 | i16;
                    } else {
                        i10 = i3;
                    }
                    i11 = i10;
                    i12 = i2 & KeyResolver23.KEY_LENGTH;
                    if (i12 != 0) {
                        i13 = i11 | 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(dialogProperties)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i13 = i11 | i14;
                    } else {
                        i13 = i11;
                    }
                    if ((i13 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        function8 = function7;
                        shape2 = medium;
                        j3 = j2;
                        dialogProperties2 = dialogProperties;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) == 0) {
                            if (i4 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if ((i2 & 32) != 0) {
                                i13 &= -458753;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 64) != 0) {
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                i13 &= -3670017;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i12 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                        } else {
                            if (i4 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if ((i2 & 32) != 0) {
                                i13 &= -458753;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 64) != 0) {
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                i13 &= -3670017;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i12 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                        }
                        i15 = i13;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function19 = function5;
                        final Modifier modifier7 = modifier2;
                        final Function2<? super Composer, ? super Integer, Unit> function110 = function6;
                        final Function2<? super Composer, ? super Integer, Unit> function111 = function7;
                        final Shape shape6 = medium;
                        final long j11 = jM731getSurface0d7_KjU;
                        final long j12 = jM745contentColorForek8zF_U;
                        DialogProperties dialogProperties7 = dialogProperties3;
                        AndroidDialog_androidKt.Dialog(function0, dialogProperties7, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i20) {
                                if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                                    }
                                    AlertDialogKt.m703AlertDialogContentWMdw5o4(function19, modifier7, function110, function111, shape6, j11, j12, composer3, 0, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                        composer2 = composerStartRestartGroup;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function8 = function7;
                        shape2 = medium;
                        j3 = jM745contentColorForek8zF_U;
                        dialogProperties2 = dialogProperties7;
                    }
                    function9 = function6;
                    j4 = jM731getSurface0d7_KjU;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i20) {
                                AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                function7 = function4;
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        medium = shape;
                        if (composerStartRestartGroup.changed(medium)) {
                        }
                        i3 |= i17;
                    } else {
                        medium = shape;
                    }
                    i3 |= i17;
                } else {
                    medium = shape;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        jM731getSurface0d7_KjU = j;
                        if (composerStartRestartGroup.changed(jM731getSurface0d7_KjU)) {
                        }
                        i3 |= i18;
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    i3 |= i18;
                } else {
                    jM731getSurface0d7_KjU = j;
                }
                if ((i & 12582912) == 0) {
                    int i112 = i3;
                    if ((i2 & 128) == 0) {
                        i16 = 4194304;
                    } else {
                        i16 = 4194304;
                    }
                    i10 = i112 | i16;
                } else {
                    i10 = i3;
                }
                i11 = i10;
                i12 = i2 & KeyResolver23.KEY_LENGTH;
                if (i12 != 0) {
                    i13 = i11 | 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(dialogProperties)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i13 = i11 | i14;
                } else {
                    i13 = i11;
                }
                if ((i13 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function8 = function7;
                    shape2 = medium;
                    j3 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i4 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i13 &= -458753;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 64) != 0) {
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            i13 &= -3670017;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i12 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                    } else {
                        if (i4 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i13 &= -458753;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 64) != 0) {
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            i13 &= -3670017;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i12 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                    }
                    i15 = i13;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function112 = function5;
                    final Modifier modifier8 = modifier2;
                    final Function2<? super Composer, ? super Integer, Unit> function113 = function6;
                    final Function2<? super Composer, ? super Integer, Unit> function114 = function7;
                    final Shape shape7 = medium;
                    final long j13 = jM731getSurface0d7_KjU;
                    final long j14 = jM745contentColorForek8zF_U;
                    DialogProperties dialogProperties8 = dialogProperties3;
                    AndroidDialog_androidKt.Dialog(function0, dialogProperties8, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i20) {
                            if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                                }
                                AlertDialogKt.m703AlertDialogContentWMdw5o4(function112, modifier8, function113, function114, shape7, j13, j14, composer3, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function8 = function7;
                    shape2 = medium;
                    j3 = jM745contentColorForek8zF_U;
                    dialogProperties2 = dialogProperties8;
                }
                function9 = function6;
                j4 = jM731getSurface0d7_KjU;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i20) {
                            AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 384;
            modifier2 = modifier;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function6 = function3;
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function7 = function4;
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((196608 & i) == 0) {
                        if ((i2 & 32) == 0) {
                            medium = shape;
                            if (composerStartRestartGroup.changed(medium)) {
                            }
                            i3 |= i17;
                        } else {
                            medium = shape;
                        }
                        i3 |= i17;
                    } else {
                        medium = shape;
                    }
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            jM731getSurface0d7_KjU = j;
                            if (composerStartRestartGroup.changed(jM731getSurface0d7_KjU)) {
                            }
                            i3 |= i18;
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        i3 |= i18;
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    if ((i & 12582912) == 0) {
                        int i113 = i3;
                        if ((i2 & 128) == 0) {
                            i16 = 4194304;
                        } else {
                            i16 = 4194304;
                        }
                        i10 = i113 | i16;
                    } else {
                        i10 = i3;
                    }
                    i11 = i10;
                    i12 = i2 & KeyResolver23.KEY_LENGTH;
                    if (i12 != 0) {
                        i13 = i11 | 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(dialogProperties)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i13 = i11 | i14;
                    } else {
                        i13 = i11;
                    }
                    if ((i13 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        function8 = function7;
                        shape2 = medium;
                        j3 = j2;
                        dialogProperties2 = dialogProperties;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) == 0) {
                            if (i4 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if ((i2 & 32) != 0) {
                                i13 &= -458753;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 64) != 0) {
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                i13 &= -3670017;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i12 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                        } else {
                            if (i4 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if ((i2 & 32) != 0) {
                                i13 &= -458753;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 64) != 0) {
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                i13 &= -3670017;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i12 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                        }
                        i15 = i13;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function115 = function5;
                        final Modifier modifier9 = modifier2;
                        final Function2<? super Composer, ? super Integer, Unit> function116 = function6;
                        final Function2<? super Composer, ? super Integer, Unit> function117 = function7;
                        final Shape shape8 = medium;
                        final long j15 = jM731getSurface0d7_KjU;
                        final long j16 = jM745contentColorForek8zF_U;
                        DialogProperties dialogProperties9 = dialogProperties3;
                        AndroidDialog_androidKt.Dialog(function0, dialogProperties9, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i20) {
                                if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                                    }
                                    AlertDialogKt.m703AlertDialogContentWMdw5o4(function115, modifier9, function116, function117, shape8, j15, j16, composer3, 0, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                        composer2 = composerStartRestartGroup;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function8 = function7;
                        shape2 = medium;
                        j3 = jM745contentColorForek8zF_U;
                        dialogProperties2 = dialogProperties9;
                    }
                    function9 = function6;
                    j4 = jM731getSurface0d7_KjU;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i20) {
                                AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                function7 = function4;
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        medium = shape;
                        if (composerStartRestartGroup.changed(medium)) {
                        }
                        i3 |= i17;
                    } else {
                        medium = shape;
                    }
                    i3 |= i17;
                } else {
                    medium = shape;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        jM731getSurface0d7_KjU = j;
                        if (composerStartRestartGroup.changed(jM731getSurface0d7_KjU)) {
                        }
                        i3 |= i18;
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    i3 |= i18;
                } else {
                    jM731getSurface0d7_KjU = j;
                }
                if ((i & 12582912) == 0) {
                    int i114 = i3;
                    if ((i2 & 128) == 0) {
                        i16 = 4194304;
                    } else {
                        i16 = 4194304;
                    }
                    i10 = i114 | i16;
                } else {
                    i10 = i3;
                }
                i11 = i10;
                i12 = i2 & KeyResolver23.KEY_LENGTH;
                if (i12 != 0) {
                    i13 = i11 | 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(dialogProperties)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i13 = i11 | i14;
                } else {
                    i13 = i11;
                }
                if ((i13 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function8 = function7;
                    shape2 = medium;
                    j3 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i4 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i13 &= -458753;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 64) != 0) {
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            i13 &= -3670017;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i12 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                    } else {
                        if (i4 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i13 &= -458753;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 64) != 0) {
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            i13 &= -3670017;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i12 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                    }
                    i15 = i13;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function118 = function5;
                    final Modifier modifier10 = modifier2;
                    final Function2<? super Composer, ? super Integer, Unit> function119 = function6;
                    final Function2<? super Composer, ? super Integer, Unit> function1110 = function7;
                    final Shape shape9 = medium;
                    final long j17 = jM731getSurface0d7_KjU;
                    final long j18 = jM745contentColorForek8zF_U;
                    DialogProperties dialogProperties10 = dialogProperties3;
                    AndroidDialog_androidKt.Dialog(function0, dialogProperties10, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i20) {
                            if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                                }
                                AlertDialogKt.m703AlertDialogContentWMdw5o4(function118, modifier10, function119, function1110, shape9, j17, j18, composer3, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function8 = function7;
                    shape2 = medium;
                    j3 = jM745contentColorForek8zF_U;
                    dialogProperties2 = dialogProperties10;
                }
                function9 = function6;
                j4 = jM731getSurface0d7_KjU;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i20) {
                            AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            function6 = function3;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function7 = function4;
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        medium = shape;
                        if (composerStartRestartGroup.changed(medium)) {
                        }
                        i3 |= i17;
                    } else {
                        medium = shape;
                    }
                    i3 |= i17;
                } else {
                    medium = shape;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        jM731getSurface0d7_KjU = j;
                        if (composerStartRestartGroup.changed(jM731getSurface0d7_KjU)) {
                        }
                        i3 |= i18;
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    i3 |= i18;
                } else {
                    jM731getSurface0d7_KjU = j;
                }
                if ((i & 12582912) == 0) {
                    int i115 = i3;
                    if ((i2 & 128) == 0) {
                        i16 = 4194304;
                    } else {
                        i16 = 4194304;
                    }
                    i10 = i115 | i16;
                } else {
                    i10 = i3;
                }
                i11 = i10;
                i12 = i2 & KeyResolver23.KEY_LENGTH;
                if (i12 != 0) {
                    i13 = i11 | 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(dialogProperties)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i13 = i11 | i14;
                } else {
                    i13 = i11;
                }
                if ((i13 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function8 = function7;
                    shape2 = medium;
                    j3 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i4 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i13 &= -458753;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 64) != 0) {
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            i13 &= -3670017;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i12 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                    } else {
                        if (i4 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i13 &= -458753;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 64) != 0) {
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            i13 &= -3670017;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i12 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                    }
                    i15 = i13;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function1111 = function5;
                    final Modifier modifier11 = modifier2;
                    final Function2<? super Composer, ? super Integer, Unit> function1112 = function6;
                    final Function2<? super Composer, ? super Integer, Unit> function1113 = function7;
                    final Shape shape10 = medium;
                    final long j19 = jM731getSurface0d7_KjU;
                    final long j110 = jM745contentColorForek8zF_U;
                    DialogProperties dialogProperties11 = dialogProperties3;
                    AndroidDialog_androidKt.Dialog(function0, dialogProperties11, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i20) {
                            if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                                }
                                AlertDialogKt.m703AlertDialogContentWMdw5o4(function1111, modifier11, function1112, function1113, shape10, j19, j110, composer3, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function8 = function7;
                    shape2 = medium;
                    j3 = jM745contentColorForek8zF_U;
                    dialogProperties2 = dialogProperties11;
                }
                function9 = function6;
                j4 = jM731getSurface0d7_KjU;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i20) {
                            AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            function7 = function4;
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    medium = shape;
                    if (composerStartRestartGroup.changed(medium)) {
                    }
                    i3 |= i17;
                } else {
                    medium = shape;
                }
                i3 |= i17;
            } else {
                medium = shape;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    jM731getSurface0d7_KjU = j;
                    if (composerStartRestartGroup.changed(jM731getSurface0d7_KjU)) {
                    }
                    i3 |= i18;
                } else {
                    jM731getSurface0d7_KjU = j;
                }
                i3 |= i18;
            } else {
                jM731getSurface0d7_KjU = j;
            }
            if ((i & 12582912) == 0) {
                int i116 = i3;
                if ((i2 & 128) == 0) {
                    i16 = 4194304;
                } else {
                    i16 = 4194304;
                }
                i10 = i116 | i16;
            } else {
                i10 = i3;
            }
            i11 = i10;
            i12 = i2 & KeyResolver23.KEY_LENGTH;
            if (i12 != 0) {
                i13 = i11 | 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(dialogProperties)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i13 = i11 | i14;
            } else {
                i13 = i11;
            }
            if ((i13 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                function8 = function7;
                shape2 = medium;
                j3 = j2;
                dialogProperties2 = dialogProperties;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i4 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if ((i2 & 32) != 0) {
                        i13 &= -458753;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 64) != 0) {
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        i13 &= -3670017;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i12 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                } else {
                    if (i4 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if ((i2 & 32) != 0) {
                        i13 &= -458753;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 64) != 0) {
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        i13 &= -3670017;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i12 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                }
                i15 = i13;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                }
                final Function2<? super Composer, ? super Integer, Unit> function1114 = function5;
                final Modifier modifier12 = modifier2;
                final Function2<? super Composer, ? super Integer, Unit> function1115 = function6;
                final Function2<? super Composer, ? super Integer, Unit> function1116 = function7;
                final Shape shape11 = medium;
                final long j111 = jM731getSurface0d7_KjU;
                final long j112 = jM745contentColorForek8zF_U;
                DialogProperties dialogProperties12 = dialogProperties3;
                AndroidDialog_androidKt.Dialog(function0, dialogProperties12, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i20) {
                        if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                            }
                            AlertDialogKt.m703AlertDialogContentWMdw5o4(function1114, modifier12, function1115, function1116, shape11, j111, j112, composer3, 0, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                function8 = function7;
                shape2 = medium;
                j3 = jM745contentColorForek8zF_U;
                dialogProperties2 = dialogProperties12;
            }
            function9 = function6;
            j4 = jM731getSurface0d7_KjU;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i20) {
                        AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        function5 = function2;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                if (composerStartRestartGroup.changed(modifier2)) {
                    i5 = KeyResolver23.KEY_LENGTH;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function6 = function3;
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function7 = function4;
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((196608 & i) == 0) {
                        if ((i2 & 32) == 0) {
                            medium = shape;
                            if (composerStartRestartGroup.changed(medium)) {
                            }
                            i3 |= i17;
                        } else {
                            medium = shape;
                        }
                        i3 |= i17;
                    } else {
                        medium = shape;
                    }
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            jM731getSurface0d7_KjU = j;
                            if (composerStartRestartGroup.changed(jM731getSurface0d7_KjU)) {
                            }
                            i3 |= i18;
                        } else {
                            jM731getSurface0d7_KjU = j;
                        }
                        i3 |= i18;
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    if ((i & 12582912) == 0) {
                        int i117 = i3;
                        if ((i2 & 128) == 0) {
                            i16 = 4194304;
                        } else {
                            i16 = 4194304;
                        }
                        i10 = i117 | i16;
                    } else {
                        i10 = i3;
                    }
                    i11 = i10;
                    i12 = i2 & KeyResolver23.KEY_LENGTH;
                    if (i12 != 0) {
                        i13 = i11 | 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(dialogProperties)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i13 = i11 | i14;
                    } else {
                        i13 = i11;
                    }
                    if ((i13 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        modifier3 = modifier2;
                        function8 = function7;
                        shape2 = medium;
                        j3 = j2;
                        dialogProperties2 = dialogProperties;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) == 0) {
                            if (i4 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if ((i2 & 32) != 0) {
                                i13 &= -458753;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 64) != 0) {
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                i13 &= -3670017;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i12 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                        } else {
                            if (i4 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                function6 = null;
                            }
                            if (i8 != 0) {
                                function7 = null;
                            }
                            if ((i2 & 32) != 0) {
                                i13 &= -458753;
                                medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                            }
                            if ((i2 & 64) != 0) {
                                jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                                i13 &= -3670017;
                            }
                            if ((i2 & 128) != 0) {
                                jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                                i13 &= -29360129;
                            } else {
                                jM745contentColorForek8zF_U = j2;
                            }
                            if (i12 != 0) {
                                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                            } else {
                                dialogProperties3 = dialogProperties;
                            }
                        }
                        i15 = i13;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                        }
                        final Function2<? super Composer, ? super Integer, Unit> function1117 = function5;
                        final Modifier modifier13 = modifier2;
                        final Function2<? super Composer, ? super Integer, Unit> function1118 = function6;
                        final Function2<? super Composer, ? super Integer, Unit> function1119 = function7;
                        final Shape shape12 = medium;
                        final long j113 = jM731getSurface0d7_KjU;
                        final long j114 = jM745contentColorForek8zF_U;
                        DialogProperties dialogProperties13 = dialogProperties3;
                        AndroidDialog_androidKt.Dialog(function0, dialogProperties13, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i20) {
                                if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                                    }
                                    AlertDialogKt.m703AlertDialogContentWMdw5o4(function1117, modifier13, function1118, function1119, shape12, j113, j114, composer3, 0, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                        composer2 = composerStartRestartGroup;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        function8 = function7;
                        shape2 = medium;
                        j3 = jM745contentColorForek8zF_U;
                        dialogProperties2 = dialogProperties13;
                    }
                    function9 = function6;
                    j4 = jM731getSurface0d7_KjU;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                invoke((Composer) obj, ((Number) obj2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i20) {
                                AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                function7 = function4;
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        medium = shape;
                        if (composerStartRestartGroup.changed(medium)) {
                        }
                        i3 |= i17;
                    } else {
                        medium = shape;
                    }
                    i3 |= i17;
                } else {
                    medium = shape;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        jM731getSurface0d7_KjU = j;
                        if (composerStartRestartGroup.changed(jM731getSurface0d7_KjU)) {
                        }
                        i3 |= i18;
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    i3 |= i18;
                } else {
                    jM731getSurface0d7_KjU = j;
                }
                if ((i & 12582912) == 0) {
                    int i118 = i3;
                    if ((i2 & 128) == 0) {
                        i16 = 4194304;
                    } else {
                        i16 = 4194304;
                    }
                    i10 = i118 | i16;
                } else {
                    i10 = i3;
                }
                i11 = i10;
                i12 = i2 & KeyResolver23.KEY_LENGTH;
                if (i12 != 0) {
                    i13 = i11 | 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(dialogProperties)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i13 = i11 | i14;
                } else {
                    i13 = i11;
                }
                if ((i13 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function8 = function7;
                    shape2 = medium;
                    j3 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i4 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i13 &= -458753;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 64) != 0) {
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            i13 &= -3670017;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i12 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                    } else {
                        if (i4 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i13 &= -458753;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 64) != 0) {
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            i13 &= -3670017;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i12 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                    }
                    i15 = i13;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function11110 = function5;
                    final Modifier modifier14 = modifier2;
                    final Function2<? super Composer, ? super Integer, Unit> function11111 = function6;
                    final Function2<? super Composer, ? super Integer, Unit> function11112 = function7;
                    final Shape shape13 = medium;
                    final long j115 = jM731getSurface0d7_KjU;
                    final long j116 = jM745contentColorForek8zF_U;
                    DialogProperties dialogProperties14 = dialogProperties3;
                    AndroidDialog_androidKt.Dialog(function0, dialogProperties14, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i20) {
                            if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                                }
                                AlertDialogKt.m703AlertDialogContentWMdw5o4(function11110, modifier14, function11111, function11112, shape13, j115, j116, composer3, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function8 = function7;
                    shape2 = medium;
                    j3 = jM745contentColorForek8zF_U;
                    dialogProperties2 = dialogProperties14;
                }
                function9 = function6;
                j4 = jM731getSurface0d7_KjU;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i20) {
                            AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            function6 = function3;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function7 = function4;
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        medium = shape;
                        if (composerStartRestartGroup.changed(medium)) {
                        }
                        i3 |= i17;
                    } else {
                        medium = shape;
                    }
                    i3 |= i17;
                } else {
                    medium = shape;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        jM731getSurface0d7_KjU = j;
                        if (composerStartRestartGroup.changed(jM731getSurface0d7_KjU)) {
                        }
                        i3 |= i18;
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    i3 |= i18;
                } else {
                    jM731getSurface0d7_KjU = j;
                }
                if ((i & 12582912) == 0) {
                    int i119 = i3;
                    if ((i2 & 128) == 0) {
                        i16 = 4194304;
                    } else {
                        i16 = 4194304;
                    }
                    i10 = i119 | i16;
                } else {
                    i10 = i3;
                }
                i11 = i10;
                i12 = i2 & KeyResolver23.KEY_LENGTH;
                if (i12 != 0) {
                    i13 = i11 | 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(dialogProperties)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i13 = i11 | i14;
                } else {
                    i13 = i11;
                }
                if ((i13 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function8 = function7;
                    shape2 = medium;
                    j3 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i4 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i13 &= -458753;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 64) != 0) {
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            i13 &= -3670017;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i12 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                    } else {
                        if (i4 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i13 &= -458753;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 64) != 0) {
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            i13 &= -3670017;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i12 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                    }
                    i15 = i13;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function11113 = function5;
                    final Modifier modifier15 = modifier2;
                    final Function2<? super Composer, ? super Integer, Unit> function11114 = function6;
                    final Function2<? super Composer, ? super Integer, Unit> function11115 = function7;
                    final Shape shape14 = medium;
                    final long j117 = jM731getSurface0d7_KjU;
                    final long j118 = jM745contentColorForek8zF_U;
                    DialogProperties dialogProperties15 = dialogProperties3;
                    AndroidDialog_androidKt.Dialog(function0, dialogProperties15, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i20) {
                            if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                                }
                                AlertDialogKt.m703AlertDialogContentWMdw5o4(function11113, modifier15, function11114, function11115, shape14, j117, j118, composer3, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function8 = function7;
                    shape2 = medium;
                    j3 = jM745contentColorForek8zF_U;
                    dialogProperties2 = dialogProperties15;
                }
                function9 = function6;
                j4 = jM731getSurface0d7_KjU;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i20) {
                            AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            function7 = function4;
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    medium = shape;
                    if (composerStartRestartGroup.changed(medium)) {
                    }
                    i3 |= i17;
                } else {
                    medium = shape;
                }
                i3 |= i17;
            } else {
                medium = shape;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    jM731getSurface0d7_KjU = j;
                    if (composerStartRestartGroup.changed(jM731getSurface0d7_KjU)) {
                    }
                    i3 |= i18;
                } else {
                    jM731getSurface0d7_KjU = j;
                }
                i3 |= i18;
            } else {
                jM731getSurface0d7_KjU = j;
            }
            if ((i & 12582912) == 0) {
                int i1110 = i3;
                if ((i2 & 128) == 0) {
                    i16 = 4194304;
                } else {
                    i16 = 4194304;
                }
                i10 = i1110 | i16;
            } else {
                i10 = i3;
            }
            i11 = i10;
            i12 = i2 & KeyResolver23.KEY_LENGTH;
            if (i12 != 0) {
                i13 = i11 | 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(dialogProperties)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i13 = i11 | i14;
            } else {
                i13 = i11;
            }
            if ((i13 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                function8 = function7;
                shape2 = medium;
                j3 = j2;
                dialogProperties2 = dialogProperties;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i4 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if ((i2 & 32) != 0) {
                        i13 &= -458753;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 64) != 0) {
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        i13 &= -3670017;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i12 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                } else {
                    if (i4 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if ((i2 & 32) != 0) {
                        i13 &= -458753;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 64) != 0) {
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        i13 &= -3670017;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i12 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                }
                i15 = i13;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                }
                final Function2<? super Composer, ? super Integer, Unit> function11116 = function5;
                final Modifier modifier16 = modifier2;
                final Function2<? super Composer, ? super Integer, Unit> function11117 = function6;
                final Function2<? super Composer, ? super Integer, Unit> function11118 = function7;
                final Shape shape15 = medium;
                final long j119 = jM731getSurface0d7_KjU;
                final long j1110 = jM745contentColorForek8zF_U;
                DialogProperties dialogProperties16 = dialogProperties3;
                AndroidDialog_androidKt.Dialog(function0, dialogProperties16, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i20) {
                        if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                            }
                            AlertDialogKt.m703AlertDialogContentWMdw5o4(function11116, modifier16, function11117, function11118, shape15, j119, j1110, composer3, 0, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                function8 = function7;
                shape2 = medium;
                j3 = jM745contentColorForek8zF_U;
                dialogProperties2 = dialogProperties16;
            }
            function9 = function6;
            j4 = jM731getSurface0d7_KjU;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i20) {
                        AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                function6 = function3;
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function7 = function4;
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        medium = shape;
                        if (composerStartRestartGroup.changed(medium)) {
                        }
                        i3 |= i17;
                    } else {
                        medium = shape;
                    }
                    i3 |= i17;
                } else {
                    medium = shape;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        jM731getSurface0d7_KjU = j;
                        if (composerStartRestartGroup.changed(jM731getSurface0d7_KjU)) {
                        }
                        i3 |= i18;
                    } else {
                        jM731getSurface0d7_KjU = j;
                    }
                    i3 |= i18;
                } else {
                    jM731getSurface0d7_KjU = j;
                }
                if ((i & 12582912) == 0) {
                    int i1111 = i3;
                    if ((i2 & 128) == 0) {
                        i16 = 4194304;
                    } else {
                        i16 = 4194304;
                    }
                    i10 = i1111 | i16;
                } else {
                    i10 = i3;
                }
                i11 = i10;
                i12 = i2 & KeyResolver23.KEY_LENGTH;
                if (i12 != 0) {
                    i13 = i11 | 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(dialogProperties)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i13 = i11 | i14;
                } else {
                    i13 = i11;
                }
                if ((i13 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    function8 = function7;
                    shape2 = medium;
                    j3 = j2;
                    dialogProperties2 = dialogProperties;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i4 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i13 &= -458753;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 64) != 0) {
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            i13 &= -3670017;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i12 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                    } else {
                        if (i4 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        }
                        if (i8 != 0) {
                            function7 = null;
                        }
                        if ((i2 & 32) != 0) {
                            i13 &= -458753;
                            medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                        }
                        if ((i2 & 64) != 0) {
                            jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                            i13 &= -3670017;
                        }
                        if ((i2 & 128) != 0) {
                            jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                            i13 &= -29360129;
                        } else {
                            jM745contentColorForek8zF_U = j2;
                        }
                        if (i12 != 0) {
                            dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                        } else {
                            dialogProperties3 = dialogProperties;
                        }
                    }
                    i15 = i13;
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                    }
                    final Function2<? super Composer, ? super Integer, Unit> function11119 = function5;
                    final Modifier modifier17 = modifier2;
                    final Function2<? super Composer, ? super Integer, Unit> function111110 = function6;
                    final Function2<? super Composer, ? super Integer, Unit> function111111 = function7;
                    final Shape shape16 = medium;
                    final long j1111 = jM731getSurface0d7_KjU;
                    final long j1112 = jM745contentColorForek8zF_U;
                    DialogProperties dialogProperties17 = dialogProperties3;
                    AndroidDialog_androidKt.Dialog(function0, dialogProperties17, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i20) {
                            if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                                }
                                AlertDialogKt.m703AlertDialogContentWMdw5o4(function11119, modifier17, function111110, function111111, shape16, j1111, j1112, composer3, 0, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                    composer2 = composerStartRestartGroup;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    function8 = function7;
                    shape2 = medium;
                    j3 = jM745contentColorForek8zF_U;
                    dialogProperties2 = dialogProperties17;
                }
                function9 = function6;
                j4 = jM731getSurface0d7_KjU;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((Composer) obj, ((Number) obj2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i20) {
                            AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            function7 = function4;
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    medium = shape;
                    if (composerStartRestartGroup.changed(medium)) {
                    }
                    i3 |= i17;
                } else {
                    medium = shape;
                }
                i3 |= i17;
            } else {
                medium = shape;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    jM731getSurface0d7_KjU = j;
                    if (composerStartRestartGroup.changed(jM731getSurface0d7_KjU)) {
                    }
                    i3 |= i18;
                } else {
                    jM731getSurface0d7_KjU = j;
                }
                i3 |= i18;
            } else {
                jM731getSurface0d7_KjU = j;
            }
            if ((i & 12582912) == 0) {
                int i1112 = i3;
                if ((i2 & 128) == 0) {
                    i16 = 4194304;
                } else {
                    i16 = 4194304;
                }
                i10 = i1112 | i16;
            } else {
                i10 = i3;
            }
            i11 = i10;
            i12 = i2 & KeyResolver23.KEY_LENGTH;
            if (i12 != 0) {
                i13 = i11 | 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(dialogProperties)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i13 = i11 | i14;
            } else {
                i13 = i11;
            }
            if ((i13 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                function8 = function7;
                shape2 = medium;
                j3 = j2;
                dialogProperties2 = dialogProperties;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i4 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if ((i2 & 32) != 0) {
                        i13 &= -458753;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 64) != 0) {
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        i13 &= -3670017;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i12 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                } else {
                    if (i4 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if ((i2 & 32) != 0) {
                        i13 &= -458753;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 64) != 0) {
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        i13 &= -3670017;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i12 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                }
                i15 = i13;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                }
                final Function2<? super Composer, ? super Integer, Unit> function111112 = function5;
                final Modifier modifier18 = modifier2;
                final Function2<? super Composer, ? super Integer, Unit> function111113 = function6;
                final Function2<? super Composer, ? super Integer, Unit> function111114 = function7;
                final Shape shape17 = medium;
                final long j1113 = jM731getSurface0d7_KjU;
                final long j1114 = jM745contentColorForek8zF_U;
                DialogProperties dialogProperties18 = dialogProperties3;
                AndroidDialog_androidKt.Dialog(function0, dialogProperties18, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i20) {
                        if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                            }
                            AlertDialogKt.m703AlertDialogContentWMdw5o4(function111112, modifier18, function111113, function111114, shape17, j1113, j1114, composer3, 0, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                function8 = function7;
                shape2 = medium;
                j3 = jM745contentColorForek8zF_U;
                dialogProperties2 = dialogProperties18;
            }
            function9 = function6;
            j4 = jM731getSurface0d7_KjU;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i20) {
                        AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        function6 = function3;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                function7 = function4;
                if (composerStartRestartGroup.changedInstance(function7)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    medium = shape;
                    if (composerStartRestartGroup.changed(medium)) {
                    }
                    i3 |= i17;
                } else {
                    medium = shape;
                }
                i3 |= i17;
            } else {
                medium = shape;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    jM731getSurface0d7_KjU = j;
                    if (composerStartRestartGroup.changed(jM731getSurface0d7_KjU)) {
                    }
                    i3 |= i18;
                } else {
                    jM731getSurface0d7_KjU = j;
                }
                i3 |= i18;
            } else {
                jM731getSurface0d7_KjU = j;
            }
            if ((i & 12582912) == 0) {
                int i1113 = i3;
                if ((i2 & 128) == 0) {
                    i16 = 4194304;
                } else {
                    i16 = 4194304;
                }
                i10 = i1113 | i16;
            } else {
                i10 = i3;
            }
            i11 = i10;
            i12 = i2 & KeyResolver23.KEY_LENGTH;
            if (i12 != 0) {
                i13 = i11 | 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(dialogProperties)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i13 = i11 | i14;
            } else {
                i13 = i11;
            }
            if ((i13 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                function8 = function7;
                shape2 = medium;
                j3 = j2;
                dialogProperties2 = dialogProperties;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i4 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if ((i2 & 32) != 0) {
                        i13 &= -458753;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 64) != 0) {
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        i13 &= -3670017;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i12 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                } else {
                    if (i4 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    }
                    if (i8 != 0) {
                        function7 = null;
                    }
                    if ((i2 & 32) != 0) {
                        i13 &= -458753;
                        medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                    }
                    if ((i2 & 64) != 0) {
                        jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                        i13 &= -3670017;
                    }
                    if ((i2 & 128) != 0) {
                        jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                        i13 &= -29360129;
                    } else {
                        jM745contentColorForek8zF_U = j2;
                    }
                    if (i12 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties;
                    }
                }
                i15 = i13;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
                }
                final Function2<? super Composer, ? super Integer, Unit> function111115 = function5;
                final Modifier modifier19 = modifier2;
                final Function2<? super Composer, ? super Integer, Unit> function111116 = function6;
                final Function2<? super Composer, ? super Integer, Unit> function111117 = function7;
                final Shape shape18 = medium;
                final long j1115 = jM731getSurface0d7_KjU;
                final long j1116 = jM745contentColorForek8zF_U;
                DialogProperties dialogProperties19 = dialogProperties3;
                AndroidDialog_androidKt.Dialog(function0, dialogProperties19, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i20) {
                        if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                            }
                            AlertDialogKt.m703AlertDialogContentWMdw5o4(function111115, modifier19, function111116, function111117, shape18, j1115, j1116, composer3, 0, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer3.skipToGroupEnd();
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
                composer2 = composerStartRestartGroup;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                function8 = function7;
                shape2 = medium;
                j3 = jM745contentColorForek8zF_U;
                dialogProperties2 = dialogProperties19;
            }
            function9 = function6;
            j4 = jM731getSurface0d7_KjU;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer3, int i20) {
                        AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 24576;
        function7 = function4;
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                medium = shape;
                if (composerStartRestartGroup.changed(medium)) {
                }
                i3 |= i17;
            } else {
                medium = shape;
            }
            i3 |= i17;
        } else {
            medium = shape;
        }
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                jM731getSurface0d7_KjU = j;
                if (composerStartRestartGroup.changed(jM731getSurface0d7_KjU)) {
                }
                i3 |= i18;
            } else {
                jM731getSurface0d7_KjU = j;
            }
            i3 |= i18;
        } else {
            jM731getSurface0d7_KjU = j;
        }
        if ((i & 12582912) == 0) {
            int i1114 = i3;
            if ((i2 & 128) == 0) {
                i16 = 4194304;
            } else {
                i16 = 4194304;
            }
            i10 = i1114 | i16;
        } else {
            i10 = i3;
        }
        i11 = i10;
        i12 = i2 & KeyResolver23.KEY_LENGTH;
        if (i12 != 0) {
            i13 = i11 | 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changed(dialogProperties)) {
                i14 = 67108864;
            } else {
                i14 = 33554432;
            }
            i13 = i11 | i14;
        } else {
            i13 = i11;
        }
        if ((i13 & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i13 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
            function8 = function7;
            shape2 = medium;
            j3 = j2;
            dialogProperties2 = dialogProperties;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i4 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    function6 = null;
                }
                if (i8 != 0) {
                    function7 = null;
                }
                if ((i2 & 32) != 0) {
                    i13 &= -458753;
                    medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                }
                if ((i2 & 64) != 0) {
                    jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                    i13 &= -3670017;
                }
                if ((i2 & 128) != 0) {
                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                    i13 &= -29360129;
                } else {
                    jM745contentColorForek8zF_U = j2;
                }
                if (i12 != 0) {
                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties3 = dialogProperties;
                }
            } else {
                if (i4 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    function6 = null;
                }
                if (i8 != 0) {
                    function7 = null;
                }
                if ((i2 & 32) != 0) {
                    i13 &= -458753;
                    medium = MaterialTheme.INSTANCE.getShapes(composerStartRestartGroup, 6).getMedium();
                }
                if ((i2 & 64) != 0) {
                    jM731getSurface0d7_KjU = MaterialTheme.INSTANCE.getColors(composerStartRestartGroup, 6).m731getSurface0d7_KjU();
                    i13 &= -3670017;
                }
                if ((i2 & 128) != 0) {
                    jM745contentColorForek8zF_U = ColorsKt.m745contentColorForek8zF_U(jM731getSurface0d7_KjU, composerStartRestartGroup, (i13 >> 18) & 14);
                    i13 &= -29360129;
                } else {
                    jM745contentColorForek8zF_U = j2;
                }
                if (i12 != 0) {
                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties3 = dialogProperties;
                }
            }
            i15 = i13;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1035523925, i15, -1, "androidx.compose.material.AlertDialog (AndroidAlertDialog.android.kt:66)");
            }
            final Function2<? super Composer, ? super Integer, Unit> function111118 = function5;
            final Modifier modifier110 = modifier2;
            final Function2<? super Composer, ? super Integer, Unit> function111119 = function6;
            final Function2<? super Composer, ? super Integer, Unit> function1111110 = function7;
            final Shape shape19 = medium;
            final long j1117 = jM731getSurface0d7_KjU;
            final long j1118 = jM745contentColorForek8zF_U;
            DialogProperties dialogProperties110 = dialogProperties3;
            AndroidDialog_androidKt.Dialog(function0, dialogProperties110, ComposableLambdaKt.rememberComposableLambda(-66632952, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AlertDialogKt$AlertDialogImpl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i20) {
                    if (composer3.shouldExecute((i20 & 3) != 2, i20 & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-66632952, i20, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:183)");
                        }
                        AlertDialogKt.m703AlertDialogContentWMdw5o4(function111118, modifier110, function111119, function1111110, shape19, j1117, j1118, composer3, 0, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer3.skipToGroupEnd();
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, (i15 & 14) | 384 | (((268435454 & i15) >> 21) & 112), 0);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier2;
            function8 = function7;
            shape2 = medium;
            j3 = jM745contentColorForek8zF_U;
            dialogProperties2 = dialogProperties110;
        }
        function9 = function6;
        j4 = jM731getSurface0d7_KjU;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.AndroidAlertDialog_androidKt$AlertDialog$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i20) {
                    AndroidAlertDialog_androidKt.m710AlertDialogwqdebIU(function0, function2, modifier3, function9, function8, shape2, j4, j3, dialogProperties2, composer3, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }
}
