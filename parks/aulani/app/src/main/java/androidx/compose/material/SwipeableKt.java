package androidx.compose.material;

import androidx.autofill.HintConstants;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Swipeable.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\u001aZ\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\tH\u0007¢\u0006\u0002\u0010\u000e\u001aI\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0010\u001a\u0002H\u00022\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00120\t2\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0002\u0010\u0013\u001a³\u0001\u0010\u0014\u001a\u00020\u0015\"\u0004\b\u0000\u0010\u0002*\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e28\b\u0002\u0010\u001f\u001a2\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(!\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020#0 2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\b\b\u0002\u0010&\u001a\u00020'H\u0007¢\u0006\u0004\b(\u0010)\u001a$\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070+2\u0006\u0010,\u001a\u00020\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070-H\u0002\u001aP\u0010.\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070-2\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070 2\u0006\u00100\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0002\u001a-\u00101\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H\u00020\u00182\u0006\u0010\u0016\u001a\u0002H\u0002H\u0002¢\u0006\u0002\u00102\"*\u00103\u001a\u000204\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00018@X\u0081\u0004¢\u0006\f\u0012\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u000e\u00109\u001a\u00020:X\u0082T¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"rememberSwipeableState", "Landroidx/compose/material/SwipeableState;", "T", "", "initialValue", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "confirmStateChange", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "newValue", "", "(Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/SwipeableState;", "rememberSwipeableStateFor", "value", "onValueChange", "", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/SwipeableState;", "swipeable", "Landroidx/compose/ui/Modifier;", "state", "anchors", "", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "enabled", "reverseDirection", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "thresholds", "Lkotlin/Function2;", "from", "to", "Landroidx/compose/material/ThresholdConfig;", "resistance", "Landroidx/compose/material/ResistanceConfig;", "velocityThreshold", "Landroidx/compose/ui/unit/Dp;", "swipeable-pPrIpRY", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/SwipeableState;Ljava/util/Map;Landroidx/compose/foundation/gestures/Orientation;ZZLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ResistanceConfig;F)Landroidx/compose/ui/Modifier;", "findBounds", "", "offset", "", "computeTarget", "lastValue", "velocity", "getOffset", "(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Float;", "PreUpPostDownNestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "getPreUpPostDownNestedScrollConnection$annotations", "(Landroidx/compose/material/SwipeableState;)V", "getPreUpPostDownNestedScrollConnection", "(Landroidx/compose/material/SwipeableState;)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "SwipeableDeprecation", "", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SwipeableKt {
    private static final String SwipeableDeprecation = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.";

    public static /* synthetic */ boolean $r8$lambda$4ghchArarxhBAQsCJvsZIzdICoo(Object r0) {
        return rememberSwipeableState$lambda$1$lambda$0(r0);
    }

    public static /* synthetic */ boolean $r8$lambda$KVh0ZtdS1rDAtCTauMGIwxbeWYY(Object r0) {
        return rememberSwipeableStateFor$lambda$5$lambda$4(r0);
    }

    public static /* synthetic */ DisposableEffectResult $r8$lambda$TvG7fk7rPeSLlRL5sT0vuYbMMo8(Object r0, SwipeableState r1, Function1 r2, MutableState r3, DisposableEffectScope r4) {
        return rememberSwipeableStateFor$lambda$10$lambda$9(r0, r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: $r8$lambda$dPoWBQrwMmaVi0y9I2Y7t2-f81M, reason: not valid java name */
    public static /* synthetic */ SwipeableState m2527$r8$lambda$dPoWBQrwMmaVi0y9I2Y7t2f81M(Object r0, AnimationSpec r1, Function1 r2) {
        return rememberSwipeableState$lambda$3$lambda$2(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$sYT9qrHa4-o676uLyRgz3zDWJHs, reason: not valid java name */
    public static /* synthetic */ FixedThreshold m2528$r8$lambda$sYT9qrHa4o676uLyRgz3zDWJHs(Object r0, Object r1) {
        return swipeable_pPrIpRY$lambda$11(r0, r1);
    }

    public static final /* synthetic */ float access$computeTarget(float r0, float r1, Set r2, Function2 r3, float r4, float r5) {
        return computeTarget(r0, r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ List access$findBounds(float r0, Set r1) {
        return findBounds(r0, r1);
    }

    public static final /* synthetic */ Float access$getOffset(Map r0, Object r1) {
        return getOffset(r0, r1);
    }

    public static /* synthetic */ void getPreUpPostDownNestedScrollConnection$annotations(SwipeableState r0) {
    }

    private static final boolean rememberSwipeableState$lambda$1$lambda$0(Object r0) {
        return true;
    }

    private static final boolean rememberSwipeableStateFor$lambda$5$lambda$4(Object r0) {
        return true;
    }

    @Deprecated(message = SwipeableDeprecation)
    public static final <T> SwipeableState<T> rememberSwipeableState(final T r6, final SpringSpec<Float> r7, final Function1<? super T, Boolean> r8, Composer r9, int r10, int r11) {
        ComposerKt.sourceInformationMarkerStart(r9, -1237755169, "C(rememberSwipeableState)N(initialValue,animationSpec,confirmStateChange)465@19542L8,473@19778L178,467@19586L370:Swipeable.kt#jmzs0o");
        if ((r11 & 2) == 0) goto L6;
        r7 = SwipeableDefaults.INSTANCE.getAnimationSpec();
    L6:
        if ((r11 & 4) == 0) goto L12;
        ComposerKt.sourceInformationMarkerStart(r9, 223231207, "CC(remember):Swipeable.kt#9igjgp");
        Object r12 = r9.rememberedValue();
        if (r12 != Composer.Companion.getEmpty()) goto L10;
        r12 = new SwipeableKt$$ExternalSyntheticLambda0();
        r9.updateRememberedValue(r12);
    L10:
        r8 = (Function1) r12;
        ComposerKt.sourceInformationMarkerEnd(r9);
    L12:
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventStart(-1237755169, r10, -1, "androidx.compose.material.rememberSwipeableState (Swipeable.kt:466)");
    L14:
        Object[] r1 = new Object[0];
        Saver<SwipeableState<T>, T> r3 = SwipeableState.Companion.Saver(r7, r8);
        ComposerKt.sourceInformationMarkerStart(r9, 223238929, "CC(remember):Swipeable.kt#9igjgp");
        boolean r4 = true;
        if (((r10 & 14) ^ 6) <= 4) goto L19;
        if (r9.changedInstance(r6) == false) goto L19;
    L20:
        boolean r0 = true;
    L22:
        boolean r2 = r0 | r9.changedInstance(r7);
        if (((r10 & 896) ^ 384) <= 256) goto L27;
        if (r9.changed(r8) == false) goto L27;
    L30:
        boolean r13 = r2 | r4;
        Object r5 = r9.rememberedValue();
        if (r13 == false) goto L33;
    L34:
        r5 = new SwipeableKt$$ExternalSyntheticLambda1(r6, r7, r8);
        r9.updateRememberedValue(r5);
    L35:
        ComposerKt.sourceInformationMarkerEnd(r9);
        SwipeableState<T> r14 = (SwipeableState) RememberSaveableKt.rememberSaveable(r1, r3, (Function0) r5, r9, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L38;
        ComposerKt.traceEventEnd();
    L38:
        ComposerKt.sourceInformationMarkerEnd(r9);
        return r14;
    L33:
        if (r5 != Composer.Companion.getEmpty()) goto L35;
    L27:
        if ((r10 & 384) == 256) goto L30;
        r4 = false;
    L19:
        if ((r10 & 6) == 4) goto L20;
        r0 = false;
        goto L22
    }

    private static final SwipeableState rememberSwipeableState$lambda$3$lambda$2(Object r1, AnimationSpec r2, Function1 r3) {
        return new SwipeableState(r1, r2, r3);
    }

    @Deprecated(message = SwipeableDeprecation)
    public static final <T> SwipeableState<T> rememberSwipeableStateFor(final T r9, final Function1<? super T, Unit> r10, SpringSpec<Float> r11, Composer r12, int r13, int r14) {
        ComposerKt.sourceInformationMarkerStart(r12, 1156387078, "C(rememberSwipeableStateFor)N(value,onValueChange,animationSpec)498@20818L170,505@21019L34,506@21107L113,506@21058L162,511@21271L212,511@21225L258:Swipeable.kt#jmzs0o");
        if ((r14 & 4) == 0) goto L6;
        r11 = SwipeableDefaults.INSTANCE.getAnimationSpec();
    L6:
        if (ComposerKt.isTraceInProgress() == false) goto L8;
        ComposerKt.traceEventStart(1156387078, r13, -1, "androidx.compose.material.rememberSwipeableStateFor (Swipeable.kt:497)");
    L8:
        ComposerKt.sourceInformationMarkerStart(r12, -1108538832, "CC(remember):Swipeable.kt#9igjgp");
        Object r15 = r12.rememberedValue();
        if (r15 != Composer.Companion.getEmpty()) goto L11;
        r15 = new SwipeableState(r9, r11, new SwipeableKt$$ExternalSyntheticLambda2());
        r12.updateRememberedValue(r15);
    L11:
        final SwipeableState<T> r16 = (SwipeableState) r15;
        ComposerKt.sourceInformationMarkerEnd(r12);
        ComposerKt.sourceInformationMarkerStart(r12, -1108532536, "CC(remember):Swipeable.kt#9igjgp");
        Object r17 = r12.rememberedValue();
        boolean r4 = false;
        if (r17 != Composer.Companion.getEmpty()) goto L14;
        r17 = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        r12.updateRememberedValue(r17);
    L14:
        final MutableState r18 = (MutableState) r17;
        ComposerKt.sourceInformationMarkerEnd(r12);
        Object r2 = r18.getValue();
        ComposerKt.sourceInformationMarkerStart(r12, -1108529641, "CC(remember):Swipeable.kt#9igjgp");
        int r5 = (r13 & 14) ^ 6;
        if (r5 <= 4) goto L19;
        if (r12.changedInstance(r9) == false) goto L19;
    L20:
        boolean r7 = true;
    L22:
        SwipeableKt$rememberSwipeableStateFor$1$1 r8 = r12.rememberedValue();
        if (r7 == false) goto L25;
    L26:
        r8 = new SwipeableKt$rememberSwipeableStateFor$1$1(r9, r16, null);
        r12.updateRememberedValue(r8);
    L27:
        ComposerKt.sourceInformationMarkerEnd(r12);
        int r3 = r13 & 8;
        EffectsKt.LaunchedEffect(r9, r2, (Function2) r8, r12, r13 & 14);
        T r6 = r16.getCurrentValue();
        ComposerKt.sourceInformationMarkerStart(r12, -1108524294, "CC(remember):Swipeable.kt#9igjgp");
        if (r5 <= 4) goto L32;
        if (r12.changedInstance(r9) == false) goto L32;
    L33:
        boolean r0 = true;
    L36:
        if (((r13 & 112) ^ 48) <= 32) goto L40;
        if (r12.changed(r10) == false) goto L40;
    L41:
        r4 = true;
    L42:
        boolean r19 = r0 | r4;
        Object r1 = r12.rememberedValue();
        if (r19 == false) goto L45;
    L46:
        r1 = new SwipeableKt$$ExternalSyntheticLambda3(r9, r16, r10, r18);
        r12.updateRememberedValue(r1);
    L47:
        ComposerKt.sourceInformationMarkerEnd(r12);
        EffectsKt.DisposableEffect(r6, (Function1) r1, r12, r3);
        if (ComposerKt.isTraceInProgress() == false) goto L50;
        ComposerKt.traceEventEnd();
    L50:
        ComposerKt.sourceInformationMarkerEnd(r12);
        return r16;
    L45:
        if (r1 != Composer.Companion.getEmpty()) goto L47;
    L40:
        if ((r13 & 48) != 32) goto L42;
    L32:
        if ((r13 & 6) == 4) goto L33;
        r0 = false;
        goto L36
    L25:
        if (r8 != Composer.Companion.getEmpty()) goto L27;
    L19:
        if ((r13 & 6) == 4) goto L20;
        r7 = false;
        goto L22
    }

    private static final DisposableEffectResult rememberSwipeableStateFor$lambda$10$lambda$9(Object r0, SwipeableState r1, Function1 r2, MutableState r3, DisposableEffectScope r4) {
        if (Intrinsics.areEqual(r0, r1.getCurrentValue()) == true) goto L6;
        r2.invoke(r1.getCurrentValue());
        r3.setValue(Boolean.valueOf(!((Boolean) r3.getValue()).booleanValue()));
    L6:
        return new SwipeableKt$rememberSwipeableStateFor$lambda$10$lambda$9$$inlined$onDispose$1();
    }

    /* JADX INFO: renamed from: swipeable-pPrIpRY$default, reason: not valid java name */
    public static /* synthetic */ Modifier m2530swipeablepPrIpRY$default(Modifier r16, SwipeableState r17, Map r18, Orientation r19, boolean r20, boolean r21, MutableInteractionSource r22, Function2 r23, ResistanceConfig r24, float r25, int r26, Object r27) {
        if ((r26 & 8) == 0) goto L5;
        boolean r6 = true;
    L7:
        if ((r26 & 16) == 0) goto L9;
        boolean r7 = false;
    L11:
        if ((r26 & 32) == 0) goto L13;
        MutableInteractionSource r8 = null;
    L15:
        if ((r26 & 64) == 0) goto L17;
        Function2 r9 = new SwipeableKt$$ExternalSyntheticLambda4();
    L19:
        if ((r26 & 128) == 0) goto L21;
        ResistanceConfig r10 = SwipeableDefaults.resistanceConfig$default(SwipeableDefaults.INSTANCE, r18.keySet(), 0.0f, 0.0f, 6, null);
    L23:
        if ((r26 & 256) == 0) goto L25;
        float r11 = SwipeableDefaults.INSTANCE.m2526getVelocityThresholdD9Ej5fM();
    L27:
        return m2529swipeablepPrIpRY(r16, r17, r18, r19, r6, r7, r8, r9, r10, r11);
    L25:
        r11 = r25;
        goto L27
    L21:
        r10 = r24;
        goto L23
    L17:
        r9 = r23;
        goto L19
    L13:
        r8 = r22;
        goto L15
    L9:
        r7 = r21;
        goto L11
    L5:
        r6 = r20;
        goto L7
    }

    private static final FixedThreshold swipeable_pPrIpRY$lambda$11(Object r1, Object r2) {
        return new FixedThreshold(Dp.constructor-impl(56), null);
    }

    private static final List<Float> findBounds(float r13, Set<Float> r14) {
        Set<Float> r15 = r14;
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r15.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Object r2 = r1.next();
        if (((Number) r2).floatValue() > (((double) r13) + 0.001d)) goto L4;
        r0.add(r2);
        goto L4
    L8:
        ArrayList r3 = r0;
        Object r4 = null;
        if (r3.isEmpty() == false) goto L11;
        Object r5 = null;
    L19:
        Float r6 = (Float) r5;
        ArrayList r7 = new ArrayList();
        Iterator<T> r16 = r15.iterator();
    L21:
        if (r16.hasNext() == false) goto L25;
        Object r8 = r16.next();
        if (((Number) r8).floatValue() < (((double) r13) - 0.001d)) goto L21;
        r7.add(r8);
        goto L21
    L25:
        ArrayList r9 = r7;
        if (r9.isEmpty() == true) goto L37;
        Object r17 = r9.get(0);
        float r18 = ((Number) r17).floatValue();
        int r10 = CollectionsKt.getLastIndex(r9);
        if (1 > r10) goto L36;
        int r11 = 1;
    L31:
        Object r12 = r9.get(r11);
        float r19 = ((Number) r12).floatValue();
        if (Float.compare(r18, r19) <= 0) goto L34;
        r17 = r12;
        r18 = r19;
    L34:
        if (r11 == r10) goto L36;
        r11 = r11 + 1;
    L36:
        r4 = r17;
    L37:
        Float r20 = (Float) r4;
        if (r6 == null) goto L40;
        if (r20 != null) goto L45;
        return CollectionsKt.listOf(r6);
    L45:
        if (Intrinsics.areEqual(r6, r20) == false) goto L49;
        return CollectionsKt.listOf(r6);
    L49:
        return CollectionsKt.listOf(new Float[]{r6, r20});
    L40:
        return CollectionsKt.listOfNotNull(r20);
    L11:
        r5 = r3.get(0);
        float r21 = ((Number) r5).floatValue();
        int r22 = CollectionsKt.getLastIndex(r3);
        if (1 > r22) goto L19;
        int r23 = 1;
    L14:
        Object r110 = r3.get(r23);
        float r111 = ((Number) r110).floatValue();
        if (Float.compare(r21, r111) >= 0) goto L17;
        r5 = r110;
        r21 = r111;
    L17:
        if (r23 == r22) goto L19;
        r23 = r23 + 1;
        goto L14
    }

    private static final float computeTarget(float r3, float r4, Set<Float> r5, Function2<? super Float, ? super Float, Float> r6, float r7, float r8) {
        List<Float> r9 = findBounds(r3, r5);
        int r0 = r9.size();
        if (r0 != 0) goto L5;
        return r4;
    L5:
        if (r0 == 1) goto L22;
        float r1 = r9.get(0).floatValue();
        float r10 = r9.get(1).floatValue();
        if (r4 > r3) goto L15;
        if (r7 < r8) goto L12;
    L19:
        return r10;
    L12:
        if (r3 >= ((Number) r6.invoke(Float.valueOf(r1), Float.valueOf(r10))).floatValue()) goto L19;
    L20:
        return r1;
    L15:
        if (r7 <= (-r8)) goto L20;
        if (r3 <= ((Number) r6.invoke(Float.valueOf(r10), Float.valueOf(r1))).floatValue()) goto L20;
    L22:
        return r9.get(0).floatValue();
    }

    private static final <T> Float getOffset(Map<Float, ? extends T> r3, T r4) {
        Iterator<T> r5 = r3.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        T r0 = r5.next();
        if (Intrinsics.areEqual(((Map.Entry) r0).getValue(), r4) == false) goto L4;
    L9:
        Map.Entry r1 = (Map.Entry) r0;
        if (r1 != null) goto L12;
        return null;
    L12:
        return (Float) r1.getKey();
    L8:
        r0 = null;
        goto L9
    }

    public static final <T> NestedScrollConnection getPreUpPostDownNestedScrollConnection(SwipeableState<T> r1) {
        return new SwipeableKt$PreUpPostDownNestedScrollConnection$1(r1);
    }

    @Deprecated(message = SwipeableDeprecation)
    /* JADX INFO: renamed from: swipeable-pPrIpRY, reason: not valid java name */
    public static final <T> Modifier m2529swipeablepPrIpRY(Modifier r12, final SwipeableState<T> r13, final Map<Float, ? extends T> r14, final Orientation r15, final boolean r16, final boolean r17, final MutableInteractionSource r18, final Function2<? super T, ? super T, ? extends ThresholdConfig> r19, final ResistanceConfig r20, final float r21) {
        if (InspectableValueKt.isDebugInspectorInfoEnabled() == false) goto L5;
        Function1<InspectorInfo, Unit> r1 = new SwipeableKt$swipeablepPrIpRY$$inlined$debugInspectorInfo$1(r13, r14, r15, r16, r17, r18, r19, r20, r21);
    L7:
        return ComposedModifierKt.composed(r12, r1, new SwipeableKt$swipeable$3(r14, r13, r20, r19, r21, r15, r16, r18, r17));
    L5:
        r1 = InspectableValueKt.getNoInspectorInfo();
        goto L7
    }
}
