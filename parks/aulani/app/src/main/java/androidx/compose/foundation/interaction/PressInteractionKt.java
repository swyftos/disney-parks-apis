package androidx.compose.foundation.interaction;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: PressInteraction.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"collectIsPressedAsState", "Landroidx/compose/runtime/State;", "", "Landroidx/compose/foundation/interaction/InteractionSource;", "(Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PressInteractionKt {
    public static final State<Boolean> collectIsPressedAsState(InteractionSource r6, Composer r7, int r8) {
        ComposerKt.sourceInformationMarkerStart(r7, -1692965168, "C(collectIsPressedAsState)81@3001L34,82@3061L504,82@3040L525:PressInteraction.kt#ywyzhk");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1692965168, r8, -1, "androidx.compose.foundation.interaction.collectIsPressedAsState (PressInteraction.kt:80)");
    L5:
        ComposerKt.sourceInformationMarkerStart(r7, 853081906, "CC(remember):PressInteraction.kt#9igjgp");
        Object r0 = r7.rememberedValue();
        boolean r3 = false;
        if (r0 != Composer.Companion.getEmpty()) goto L8;
        r0 = SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        r7.updateRememberedValue(r0);
    L8:
        State<Boolean> r1 = (MutableState) r0;
        ComposerKt.sourceInformationMarkerEnd(r7);
        ComposerKt.sourceInformationMarkerStart(r7, 853084296, "CC(remember):PressInteraction.kt#9igjgp");
        int r2 = r8 & 14;
        if ((r2 ^ 6) <= 4) goto L13;
        if (r7.changed(r6) == false) goto L13;
    L14:
        r3 = true;
    L15:
        PressInteractionKt$collectIsPressedAsState$1$1 r9 = r7.rememberedValue();
        if (r3 == false) goto L18;
    L19:
        r9 = new PressInteractionKt$collectIsPressedAsState$1$1(r6, r1, null);
        r7.updateRememberedValue(r9);
    L20:
        ComposerKt.sourceInformationMarkerEnd(r7);
        EffectsKt.LaunchedEffect(r6, (Function2) r9, r7, r2);
        if (ComposerKt.isTraceInProgress() == false) goto L23;
        ComposerKt.traceEventEnd();
    L23:
        ComposerKt.sourceInformationMarkerEnd(r7);
        return r1;
    L18:
        if (r9 != Composer.Companion.getEmpty()) goto L20;
    L13:
        if ((r8 & 6) != 4) goto L15;
        goto L14
    }
}
