package androidx.activity.compose;

import androidx.activity.BackEventCompat;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: PredictiveBackHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001aZ\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032A\u0010\u0004\u001a=\b\u0001\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\b0\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0005H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006E\u0010\u0010\u001a=\b\u0001\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\b0\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0005X\u008a\u0084\u0002"}, d2 = {"PredictiveBackHandler", "", "enabled", "", "onBack", "Lkotlin/Function2;", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/activity/BackEventCompat;", "Lkotlin/jvm/JvmSuppressWildcards;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "progress", "Lkotlin/coroutines/Continuation;", "", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "activity-compose_release", "currentOnBack"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PredictiveBackHandlerKt {
    public static final void PredictiveBackHandler(final boolean r9, final Function2<Flow<BackEventCompat>, ? super Continuation<Unit>, ? extends Object> r10, Composer r11, final int r12, final int r13) {
        Composer r14 = r11.startRestartGroup(-642000585);
        ComposerKt.sourceInformation(r14, "C(PredictiveBackHandler)78@3130L28,79@3181L24,81@3230L91,86@3419L142,91@3591L38,91@3567L62,*94@3711L7,100@4006L7,102@4068L117,102@4019L166:PredictiveBackHandler.kt#q1dkbc");
        int r1 = r13 & 1;
        if (r1 == 0) goto L6;
        int r3 = r12 | 6;
    L14:
        if ((r13 & 2) == 0) goto L17;
        r3 = r3 | 48;
    L24:
        if ((r3 & 19) == 18) goto L26;
    L29:
        boolean r4 = true;
        if (r1 == 0) goto L33;
        r9 = true;
    L33:
        if (ComposerKt.isTraceInProgress() == false) goto L35;
        ComposerKt.traceEventStart(-642000585, r3, -1, "androidx.activity.compose.PredictiveBackHandler (PredictiveBackHandler.kt:76)");
    L35:
        State r0 = SnapshotStateKt.rememberUpdatedState(r10, r14, (r3 >> 3) & 14);
        ComposerKt.sourceInformationMarkerStart(r14, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(r14, -954367824, "CC(remember):Effects.kt#9igjgp");
        Object r2 = r14.rememberedValue();
        if (r2 != Composer.Companion.getEmpty()) goto L38;
        CompositionScopedCoroutineScopeCanceller r5 = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, r14));
        r14.updateRememberedValue(r5);
        r2 = r5;
    L38:
        ComposerKt.sourceInformationMarkerEnd(r14);
        CoroutineScope r6 = ((CompositionScopedCoroutineScopeCanceller) r2).getCoroutineScope();
        ComposerKt.sourceInformationMarkerEnd(r14);
        ComposerKt.sourceInformationMarkerStart(r14, 1140798889, "CC(remember):PredictiveBackHandler.kt#9igjgp");
        Object r7 = r14.rememberedValue();
        if (r7 != Composer.Companion.getEmpty()) goto L41;
        r7 = new PredictiveBackHandlerCallback(r9, r6, PredictiveBackHandler$lambda$0(r0));
        r14.updateRememberedValue(r7);
    L41:
        final PredictiveBackHandlerCallback r8 = (PredictiveBackHandlerCallback) r7;
        ComposerKt.sourceInformationMarkerEnd(r14);
        Function2<Flow<BackEventCompat>, Continuation<Unit>, Object> r15 = PredictiveBackHandler$lambda$0(r0);
        ComposerKt.sourceInformationMarkerStart(r14, 1140804988, "CC(remember):PredictiveBackHandler.kt#9igjgp");
        boolean r16 = r14.changed(r15) | r14.changed(r6);
        Object r17 = r14.rememberedValue();
        if (r16 == false) goto L44;
    L45:
        r8.setCurrentOnBack(PredictiveBackHandler$lambda$0(r0));
        r8.setOnBackScope(r6);
        r14.updateRememberedValue(Unit.INSTANCE);
    L46:
        ComposerKt.sourceInformationMarkerEnd(r14);
        Boolean r18 = Boolean.valueOf(r9);
        ComposerKt.sourceInformationMarkerStart(r14, 1140810388, "CC(remember):PredictiveBackHandler.kt#9igjgp");
        boolean r19 = r14.changedInstance(r8);
        int r20 = r3 & 14;
        if (r20 == 4) goto L50;
        r4 = false;
    L50:
        boolean r21 = r19 | r4;
        PredictiveBackHandlerKt$PredictiveBackHandler$2$1 r22 = r14.rememberedValue();
        if (r21 == false) goto L53;
    L54:
        r22 = new PredictiveBackHandlerKt$PredictiveBackHandler$2$1(r8, r9, null);
        r14.updateRememberedValue(r22);
    L55:
        ComposerKt.sourceInformationMarkerEnd(r14);
        EffectsKt.LaunchedEffect(r18, (Function2) r22, r14, r20);
        OnBackPressedDispatcherOwner r23 = LocalOnBackPressedDispatcherOwner.INSTANCE.getCurrent(r14, 6);
        if (r23 == null) goto L70;
        final OnBackPressedDispatcher r24 = r23.getOnBackPressedDispatcher();
        CompositionLocal r25 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
        ComposerKt.sourceInformationMarkerStart(r14, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object r26 = r14.consume(r25);
        ComposerKt.sourceInformationMarkerEnd(r14);
        final LifecycleOwner r27 = (LifecycleOwner) r26;
        ComposerKt.sourceInformationMarkerStart(r14, 1140825731, "CC(remember):PredictiveBackHandler.kt#9igjgp");
        boolean r28 = (r14.changedInstance(r24) | r14.changedInstance(r27)) | r14.changedInstance(r8);
        Object r29 = r14.rememberedValue();
        if (r28 == false) goto L60;
    L61:
        r29 = (Function1) new PredictiveBackHandlerKt$PredictiveBackHandler$3$1(r24, r27, r8);
        r14.updateRememberedValue(r29);
    L62:
        ComposerKt.sourceInformationMarkerEnd(r14);
        EffectsKt.DisposableEffect(r27, r24, (Function1) r29, r14, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L65;
        ComposerKt.traceEventEnd();
    L65:
        ScopeUpdateScope r110 = r14.endRestartGroup();
        if (r110 == null) goto L71;
        r110.updateScope(new AnonymousClass4(r9, r10, r12, r13));
        return;
    L71:
        return;
    L60:
        if (r29 != Composer.Companion.getEmpty()) goto L62;
    L70:
        throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner".toString());
    L53:
        if (r22 != Composer.Companion.getEmpty()) goto L55;
    L44:
        if (r17 != Composer.Companion.getEmpty()) goto L46;
    L26:
        if (r14.getSkipping() == false) goto L29;
        r14.skipToGroupEnd();
        goto L65
    L17:
        if ((r12 & 48) != 0) goto L24;
        if (r14.changedInstance(r10) == false) goto L21;
        int r30 = 32;
    L22:
        r3 = r3 | r30;
        goto L24
    L21:
        r30 = 16;
        goto L22
    L6:
        if ((r12 & 6) == 0) goto L8;
        r3 = r12;
        goto L14
    L8:
        if (r14.changed(r9) == false) goto L10;
        int r31 = 4;
    L11:
        r3 = r31 | r12;
        goto L14
    L10:
        r31 = 2;
        goto L11
    }

    private static final Function2<Flow<BackEventCompat>, Continuation<Unit>, Object> PredictiveBackHandler$lambda$0(State<? extends Function2<Flow<BackEventCompat>, ? super Continuation<Unit>, ? extends Object>> r0) {
        return (Function2) r0.getValue();
    }
}
