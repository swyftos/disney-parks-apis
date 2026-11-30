package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: AlertDialog.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class AlertDialogKt$AlertDialogImpl$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ Function2<Composer, Integer, Unit> $buttons;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ Shape $shape;
    final /* synthetic */ Function2<Composer, Integer, Unit> $text;
    final /* synthetic */ Function2<Composer, Integer, Unit> $title;

    public AlertDialogKt$AlertDialogImpl$2(Function2<? super Composer, ? super Integer, Unit> r1, Modifier r2, Function2<? super Composer, ? super Integer, Unit> r3, Function2<? super Composer, ? super Integer, Unit> r4, Shape r5, long r6, long r8) {
        this.$buttons = r1;
        this.$modifier = r2;
        this.$title = r3;
        this.$text = r4;
        this.$shape = r5;
        this.$backgroundColor = r6;
        this.$contentColor = r8;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        invoke((Composer) r1, ((Number) r2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer r13, int r14) {
        ComposerKt.sourceInformation(r13, "C181@7963L260:AlertDialog.kt#jmzs0o");
        if ((r14 & 3) == 2) goto L5;
        boolean r2 = true;
    L7:
        if (r13.shouldExecute(r2, r14 & 1) == true) goto L9;
        r13.skipToGroupEnd();
        return;
    L9:
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(-488319269, r14, -1, "androidx.compose.material.AlertDialogImpl.<anonymous> (AlertDialog.kt:181)");
    L11:
        AlertDialogKt.m2157AlertDialogContentWMdw5o4(this.$buttons, this.$modifier, this.$title, this.$text, this.$shape, this.$backgroundColor, this.$contentColor, r13, 0, 0);
        if (ComposerKt.isTraceInProgress() == false) goto L17;
        ComposerKt.traceEventEnd();
        return;
    L17:
        return;
    L5:
        r2 = false;
        goto L7
    }
}
