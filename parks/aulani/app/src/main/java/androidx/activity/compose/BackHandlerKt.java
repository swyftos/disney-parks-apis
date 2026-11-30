package androidx.activity.compose;

import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: BackHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\u0010\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005X\u008a\u0084\u0002"}, d2 = {"BackHandler", "", "enabled", "", "onBack", "Lkotlin/Function0;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "activity-compose_release", "currentOnBack"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BackHandlerKt {
    public static final /* synthetic */ Function0 access$BackHandler$lambda$0(State r0) {
        return BackHandler$lambda$0(r0);
    }

    public static final void BackHandler(final boolean r7, final Function0<Unit> r8, Composer r9, final int r10, final int r11) {
        Composer r12 = r9.startRestartGroup(-361453782);
        ComposerKt.sourceInformation(r12, "C(BackHandler)83@3466L28,85@3596L171,93@3868L36,93@3857L47,*95@3985L7,100@4279L7,101@4340L233,101@4291L282:BackHandler.kt#q1dkbc");
        int r1 = r11 & 1;
        if (r1 == 0) goto L6;
        int r3 = r10 | 6;
    L14:
        if ((r11 & 2) == 0) goto L17;
        r3 = r3 | 48;
    L24:
        if ((r3 & 19) == 18) goto L26;
    L29:
        boolean r4 = true;
        if (r1 == 0) goto L33;
        r7 = true;
    L33:
        if (ComposerKt.isTraceInProgress() == false) goto L35;
        ComposerKt.traceEventStart(-361453782, r3, -1, "androidx.activity.compose.BackHandler (BackHandler.kt:81)");
    L35:
        final State r0 = SnapshotStateKt.rememberUpdatedState(r8, r12, (r3 >> 3) & 14);
        ComposerKt.sourceInformationMarkerStart(r12, -41177256, "CC(remember):BackHandler.kt#9igjgp");
        Object r2 = r12.rememberedValue();
        if (r2 != Composer.Companion.getEmpty()) goto L38;
        r2 = new BackHandlerKt$BackHandler$backCallback$1$1(r7, r0);
        r12.updateRememberedValue(r2);
    L38:
        final BackHandlerKt$BackHandler$backCallback$1$1 r5 = (BackHandlerKt$BackHandler$backCallback$1$1) r2;
        ComposerKt.sourceInformationMarkerEnd(r12);
        ComposerKt.sourceInformationMarkerStart(r12, -41168687, "CC(remember):BackHandler.kt#9igjgp");
        if ((r3 & 14) == 4) goto L42;
        r4 = false;
    L42:
        Object r6 = r12.rememberedValue();
        if (r4 == false) goto L45;
    L46:
        r6 = (Function0) new BackHandlerKt$BackHandler$1$1(r5, r7);
        r12.updateRememberedValue(r6);
    L47:
        ComposerKt.sourceInformationMarkerEnd(r12);
        EffectsKt.SideEffect((Function0) r6, r12, 0);
        OnBackPressedDispatcherOwner r13 = LocalOnBackPressedDispatcherOwner.INSTANCE.getCurrent(r12, 6);
        if (r13 == null) goto L62;
        final OnBackPressedDispatcher r14 = r13.getOnBackPressedDispatcher();
        CompositionLocal r15 = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
        ComposerKt.sourceInformationMarkerStart(r12, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        Object r16 = r12.consume(r15);
        ComposerKt.sourceInformationMarkerEnd(r12);
        final LifecycleOwner r17 = (LifecycleOwner) r16;
        ComposerKt.sourceInformationMarkerStart(r12, -41153386, "CC(remember):BackHandler.kt#9igjgp");
        boolean r18 = r12.changedInstance(r14) | r12.changedInstance(r17);
        Object r19 = r12.rememberedValue();
        if (r18 == false) goto L52;
    L53:
        r19 = (Function1) new BackHandlerKt$BackHandler$2$1(r14, r17, r5);
        r12.updateRememberedValue(r19);
    L54:
        ComposerKt.sourceInformationMarkerEnd(r12);
        EffectsKt.DisposableEffect(r17, r14, (Function1) r19, r12, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L57;
        ComposerKt.traceEventEnd();
    L57:
        ScopeUpdateScope r20 = r12.endRestartGroup();
        if (r20 == null) goto L63;
        r20.updateScope(new AnonymousClass3(r7, r8, r10, r11));
        return;
    L63:
        return;
    L52:
        if (r19 != Composer.Companion.getEmpty()) goto L54;
    L62:
        throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner".toString());
    L45:
        if (r6 != Composer.Companion.getEmpty()) goto L47;
    L26:
        if (r12.getSkipping() == false) goto L29;
        r12.skipToGroupEnd();
        goto L57
    L17:
        if ((r10 & 48) != 0) goto L24;
        if (r12.changedInstance(r8) == false) goto L21;
        int r21 = 32;
    L22:
        r3 = r3 | r21;
        goto L24
    L21:
        r21 = 16;
        goto L22
    L6:
        if ((r10 & 6) == 0) goto L8;
        r3 = r10;
        goto L14
    L8:
        if (r12.changed(r7) == false) goto L10;
        int r22 = 4;
    L11:
        r3 = r22 | r10;
        goto L14
    L10:
        r22 = 2;
        goto L11
    }

    private static final Function0<Unit> BackHandler$lambda$0(State<? extends Function0<Unit>> r0) {
        return (Function0) r0.getValue();
    }
}
