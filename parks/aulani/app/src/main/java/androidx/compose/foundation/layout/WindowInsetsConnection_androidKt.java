package androidx.compose.foundation.layout;

import android.view.View;
import android.view.ViewConfiguration;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: WindowInsetsConnection.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0006\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0007\u001a\u001f\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\b\u0010\t\"\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"imeNestedScroll", "Landroidx/compose/ui/Modifier;", "rememberWindowInsetsConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "windowInsets", "Landroidx/compose/foundation/layout/AndroidWindowInsets;", "side", "Landroidx/compose/foundation/layout/WindowInsetsSides;", "rememberWindowInsetsConnection-VRgvIgI", "(Landroidx/compose/foundation/layout/AndroidWindowInsets;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Inflection", "", "PlatformFlingScrollFriction", "GravityEarth", "InchesPerMeter", "DecelerationRate", "", "DecelMinusOne", "StartTension", "EndTension", "P1", "P2", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class WindowInsetsConnection_androidKt {
    private static final double DecelMinusOne = 0.0d;
    private static final double DecelerationRate = 0.0d;
    private static final float EndTension = 1.0f;
    private static final float GravityEarth = 9.80665f;
    private static final float InchesPerMeter = 39.37f;
    private static final float Inflection = 0.35f;
    private static final float P1 = 0.175f;
    private static final float P2 = 0.35000002f;
    private static final float PlatformFlingScrollFriction = 0.0f;
    private static final float StartTension = 0.5f;

    public static /* synthetic */ DisposableEffectResult $r8$lambda$M2oCDO5fyUVEiI1x_2EAyvZmQBU(WindowInsetsNestedScrollConnection r0, DisposableEffectScope r1) {
        return rememberWindowInsetsConnection_VRgvIgI$lambda$4$lambda$3(r0, r1);
    }

    public static final /* synthetic */ double access$getDecelMinusOne$p() {
        return DecelMinusOne;
    }

    public static final /* synthetic */ double access$getDecelerationRate$p() {
        return DecelerationRate;
    }

    public static final /* synthetic */ float access$getPlatformFlingScrollFriction$p() {
        return PlatformFlingScrollFriction;
    }

    /* JADX INFO: renamed from: rememberWindowInsetsConnection-VRgvIgI, reason: not valid java name */
    public static final NestedScrollConnection m1114rememberWindowInsetsConnectionVRgvIgI(AndroidWindowInsets r6, int r7, Composer r8, int r9) {
        r8.startReplaceGroup(-1011341039);
        ComposerKt.sourceInformation(r8, "C(rememberWindowInsetsConnection)N(windowInsets,side:c#foundation.layout.WindowInsetsSides)109@4560L7,111@4673L7,112@4712L7,114@4749L157,117@4940L38,117@4911L67:WindowInsetsConnection.android.kt#2w3rfo");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1011341039, r9, -1, "androidx.compose.foundation.layout.rememberWindowInsetsConnection (WindowInsetsConnection.android.kt:105)");
    L5:
        CompositionLocal r0 = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(r8, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r1 = r8.consume(r0);
        ComposerKt.sourceInformationMarkerEnd(r8);
        SideCalculator r10 = SideCalculator.Companion.m1065chooseCalculatorni1skBw(r7, (LayoutDirection) r1);
        CompositionLocal r2 = AndroidCompositionLocals_androidKt.getLocalView();
        ComposerKt.sourceInformationMarkerStart(r8, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r3 = r8.consume(r2);
        ComposerKt.sourceInformationMarkerEnd(r8);
        View r4 = (View) r3;
        CompositionLocal r5 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r8, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r11 = r8.consume(r5);
        ComposerKt.sourceInformationMarkerEnd(r8);
        Density r12 = (Density) r11;
        ComposerKt.sourceInformationMarkerStart(r8, -1236112722, "CC(remember):WindowInsetsConnection.android.kt#9igjgp");
        if (((r9 & 14) ^ 6) <= 4) goto L10;
        if (r8.changed(r6) == false) goto L10;
    L11:
        boolean r13 = true;
    L13:
        boolean r14 = ((r13 | r8.changed(r4)) | r8.changed(r10)) | r8.changed(r12);
        Object r15 = r8.rememberedValue();
        if (r14 == false) goto L16;
    L17:
        r15 = new WindowInsetsNestedScrollConnection(r6, r4, r10, r12);
        r8.updateRememberedValue(r15);
    L18:
        final WindowInsetsNestedScrollConnection r16 = (WindowInsetsNestedScrollConnection) r15;
        ComposerKt.sourceInformationMarkerEnd(r8);
        ComposerKt.sourceInformationMarkerStart(r8, -1236106729, "CC(remember):WindowInsetsConnection.android.kt#9igjgp");
        boolean r17 = r8.changedInstance(r16);
        Object r18 = r8.rememberedValue();
        if (r17 == false) goto L21;
    L22:
        r18 = new WindowInsetsConnection_androidKt$$ExternalSyntheticLambda0(r16);
        r8.updateRememberedValue(r18);
    L23:
        ComposerKt.sourceInformationMarkerEnd(r8);
        EffectsKt.DisposableEffect(r16, (Function1) r18, r8, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L26;
        ComposerKt.traceEventEnd();
    L26:
        r8.endReplaceGroup();
        return r16;
    L21:
        if (r18 != Composer.Companion.getEmpty()) goto L23;
    L16:
        if (r15 != Composer.Companion.getEmpty()) goto L18;
    L10:
        if ((r9 & 6) == 4) goto L11;
        r13 = false;
        goto L13
    }

    static {
        PlatformFlingScrollFriction = ViewConfiguration.getScrollFriction();
        double r0 = Math.log(0.78d) / Math.log(0.9d);
        DecelerationRate = r0;
        DecelMinusOne = r0 - 1.0d;
    }

    public static final Modifier imeNestedScroll(Modifier r2) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r0 = new WindowInsetsConnection_androidKt$imeNestedScroll$$inlined$debugInspectorInfo$1();
    L7:
        return ComposedModifierKt.composed(r2, r0, AnonymousClass2.INSTANCE);
    L5:
        r0 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }

    private static final DisposableEffectResult rememberWindowInsetsConnection_VRgvIgI$lambda$4$lambda$3(final WindowInsetsNestedScrollConnection r0, DisposableEffectScope r1) {
        return new WindowInsetsConnection_androidKt$rememberWindowInsetsConnection_VRgvIgI$lambda$4$lambda$3$$inlined$onDispose$1(r0);
    }
}
