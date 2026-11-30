package androidx.activity.compose;

import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.ActivityResultRegistryOwner;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ActivityResultRegistry.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001aM\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"rememberLauncherForActivityResult", "Landroidx/activity/compose/ManagedActivityResultLauncher;", "I", "O", "contract", "Landroidx/activity/result/contract/ActivityResultContract;", "onResult", "Lkotlin/Function1;", "", "(Landroidx/activity/result/contract/ActivityResultContract;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Landroidx/activity/compose/ManagedActivityResultLauncher;", "activity-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ActivityResultRegistryKt {
    public static final <I, O> ManagedActivityResultLauncher<I, O> rememberLauncherForActivityResult(ActivityResultContract<I, O> r12, Function1<? super O, Unit> r13, Composer r14, int r15) {
        ComposerKt.sourceInformationMarkerStart(r14, -1408504823, "C(rememberLauncherForActivityResult)84@3541L30,85@3598L30,89@3767L49,*92@3905L7,96@4088L46,97@4162L73,101@4418L176,101@4362L232:ActivityResultRegistry.kt#q1dkbc");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-1408504823, r15, -1, "androidx.activity.compose.rememberLauncherForActivityResult (ActivityResultRegistry.kt:82)");
    L5:
        State r0 = SnapshotStateKt.rememberUpdatedState(r12, r14, r15 & 14);
        State r1 = SnapshotStateKt.rememberUpdatedState(r13, r14, (r15 >> 3) & 14);
        String r3 = (String) RememberSaveableKt.rememberSaveable(new Object[0], null, null, ActivityResultRegistryKt$rememberLauncherForActivityResult$key$1.INSTANCE, r14, 3072, 6);
        ActivityResultRegistryOwner r4 = LocalActivityResultRegistryOwner.INSTANCE.getCurrent(r14, 6);
        if (r4 == null) goto L26;
        ActivityResultRegistry r5 = r4.getActivityResultRegistry();
        ComposerKt.sourceInformationMarkerStart(r14, -316131648, "CC(remember):ActivityResultRegistry.kt#9igjgp");
        Object r6 = r14.rememberedValue();
        if (r6 != Composer.Companion.getEmpty()) goto L10;
        r6 = new ActivityResultLauncherHolder();
        r14.updateRememberedValue(r6);
    L10:
        ActivityResultLauncherHolder r7 = (ActivityResultLauncherHolder) r6;
        ComposerKt.sourceInformationMarkerEnd(r14);
        ComposerKt.sourceInformationMarkerStart(r14, -316129253, "CC(remember):ActivityResultRegistry.kt#9igjgp");
        Object r9 = r14.rememberedValue();
        if (r9 != Composer.Companion.getEmpty()) goto L13;
        r9 = new ManagedActivityResultLauncher(r7, r0);
        r14.updateRememberedValue(r9);
    L13:
        ManagedActivityResultLauncher<I, O> r10 = (ManagedActivityResultLauncher) r9;
        ComposerKt.sourceInformationMarkerEnd(r14);
        ComposerKt.sourceInformationMarkerStart(r14, -316120958, "CC(remember):ActivityResultRegistry.kt#9igjgp");
        boolean r2 = (((r14.changedInstance(r7) | r14.changedInstance(r5)) | r14.changed(r3)) | r14.changedInstance(r12)) | r14.changed(r1);
        ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1 r8 = r14.rememberedValue();
        if (r2 == false) goto L16;
    L19:
        ActivityResultRegistry r11 = r5;
        r8 = new ActivityResultRegistryKt$rememberLauncherForActivityResult$1$1(r7, r5, r3, r12, r1);
        r14.updateRememberedValue(r8);
    L20:
        ComposerKt.sourceInformationMarkerEnd(r14);
        EffectsKt.DisposableEffect(r11, r3, r12, (Function1) r8, r14, (r15 << 6) & 896);
        if (ComposerKt.isTraceInProgress() == false) goto L23;
        ComposerKt.traceEventEnd();
    L23:
        ComposerKt.sourceInformationMarkerEnd(r14);
        return r10;
    L16:
        if (r8 == Composer.Companion.getEmpty()) goto L19;
        r11 = r5;
        goto L20
    L26:
        throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner".toString());
    }
}
