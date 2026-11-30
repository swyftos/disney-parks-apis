package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Snackbar.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SnackbarKt$Snackbar$actionComposable$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ long $actionColor;
    final /* synthetic */ String $actionLabel;
    final /* synthetic */ SnackbarData $snackbarData;

    public static /* synthetic */ Unit $r8$lambda$fmhKEu_pk2ywXLBxOuQ6sGeFz_8(SnackbarData r0) {
        return invoke$lambda$1$lambda$0(r0);
    }

    SnackbarKt$Snackbar$actionComposable$1(long r1, SnackbarData r3, String r4) {
        this.$actionColor = r1;
        this.$snackbarData = r3;
        this.$actionLabel = r4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        invoke((Composer) r1, ((Number) r2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer r14, int r15) {
        ComposerKt.sourceInformation(r14, "C171@7661L44,172@7737L32,173@7801L21,170@7605L236:Snackbar.kt#jmzs0o");
        if ((r15 & 3) == 2) goto L5;
        boolean r2 = true;
    L7:
        if (r14.shouldExecute(r2, r15 & 1) == true) goto L9;
        r14.skipToGroupEnd();
        return;
    L9:
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(1843479216, r15, -1, "androidx.compose.material.Snackbar.<anonymous> (Snackbar.kt:170)");
    L11:
        ButtonColors r7 = ButtonDefaults.INSTANCE.m2251textButtonColorsRGew2ao(0, this.$actionColor, 0, r14, 3072, 5);
        ComposerKt.sourceInformationMarkerStart(r14, 2057005456, "CC(remember):Snackbar.kt#9igjgp");
        boolean r1 = r14.changedInstance(this.$snackbarData);
        final SnackbarData r3 = this.$snackbarData;
        Object r4 = r14.rememberedValue();
        if (r1 == false) goto L14;
    L15:
        r4 = new SnackbarKt$Snackbar$actionComposable$1$$ExternalSyntheticLambda0(r3);
        r14.updateRememberedValue(r4);
    L16:
        ComposerKt.sourceInformationMarkerEnd(r14);
        final String r0 = this.$actionLabel;
        ButtonKt.TextButton((Function0) r4, null, false, null, null, null, null, r7, null, ComposableLambdaKt.rememberComposableLambda(-929149933, true, new AnonymousClass2(r0), r14, 54), r14, 805306368, 382);
        if (ComposerKt.isTraceInProgress() == false) goto L22;
        ComposerKt.traceEventEnd();
        return;
    L22:
        return;
    L14:
        if (r4 != Composer.Companion.getEmpty()) goto L16;
    L5:
        r2 = false;
        goto L7
    }

    private static final Unit invoke$lambda$1$lambda$0(SnackbarData r0) {
        r0.performAction();
        return Unit.INSTANCE;
    }
}
