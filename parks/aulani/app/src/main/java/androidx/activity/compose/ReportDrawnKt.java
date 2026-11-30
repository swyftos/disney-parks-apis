package androidx.activity.compose;

import androidx.activity.FullyDrawnReporter;
import androidx.activity.FullyDrawnReporterOwner;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ReportDrawn.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a+\u0010\u0003\u001a\u00020\u00012\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\u0007¢\u0006\u0002\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"ReportDrawn", "", "(Landroidx/compose/runtime/Composer;I)V", "ReportDrawnAfter", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ReportDrawnWhen", "predicate", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "activity-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ReportDrawnKt {
    public static final void ReportDrawnWhen(final Function0<Boolean> r5, Composer r6, final int r7) {
        Composer r8 = r6.startRestartGroup(-2047119994);
        ComposerKt.sourceInformation(r8, "C(ReportDrawnWhen)117@4373L7,118@4463L263,118@4415L311:ReportDrawn.kt#q1dkbc");
        if ((r7 & 6) == 0) goto L5;
        int r1 = r7;
    L11:
        if ((r1 & 3) != 2) goto L17;
        if (r8.getSkipping() == false) goto L17;
        r8.skipToGroupEnd();
    L36:
        ScopeUpdateScope r9 = r8.endRestartGroup();
        if (r9 == null) goto L47;
        r9.updateScope(new C00602(r5, r7));
        return;
    L47:
        return;
    L17:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(-2047119994, r1, -1, "androidx.activity.compose.ReportDrawnWhen (ReportDrawn.kt:116)");
    L19:
        FullyDrawnReporterOwner r0 = LocalFullyDrawnReporterOwner.INSTANCE.getCurrent(r8, 6);
        if (r0 == null) goto L41;
        final FullyDrawnReporter r2 = r0.getFullyDrawnReporter();
        if (r2 == null) goto L41;
        ComposerKt.sourceInformationMarkerStart(r8, 530578081, "CC(remember):ReportDrawn.kt#9igjgp");
        boolean r3 = r8.changedInstance(r2);
        if ((r1 & 14) != 4) goto L27;
        boolean r4 = true;
    L28:
        boolean r10 = r4 | r3;
        Object r11 = r8.rememberedValue();
        if (r10 == false) goto L31;
    L32:
        r11 = (Function1) new ReportDrawnKt$ReportDrawnWhen$1$1(r2, r5);
        r8.updateRememberedValue(r11);
    L33:
        ComposerKt.sourceInformationMarkerEnd(r8);
        EffectsKt.DisposableEffect(r2, r5, (Function1) r11, r8, (r1 << 3) & 112);
        if (ComposerKt.isTraceInProgress() == false) goto L36;
        ComposerKt.traceEventEnd();
        goto L36
    L31:
        if (r11 != Composer.Companion.getEmpty()) goto L33;
    L27:
        r4 = false;
    L41:
        if (ComposerKt.isTraceInProgress() == false) goto L43;
        ComposerKt.traceEventEnd();
    L43:
        ScopeUpdateScope r12 = r8.endRestartGroup();
        if (r12 == null) goto L48;
        r12.updateScope(new ReportDrawnKt$ReportDrawnWhen$fullyDrawnReporter$1(r5, r7));
        return;
    L48:
        return;
    L5:
        if (r8.changedInstance(r5) == false) goto L7;
        int r13 = 4;
    L8:
        r1 = r13 | r7;
        goto L11
    L7:
        r13 = 2;
        goto L8
    }

    public static final void ReportDrawn(Composer r3, final int r4) {
        Composer r5 = r3.startRestartGroup(-1357012904);
        ComposerKt.sourceInformation(r5, "C(ReportDrawn)135@4981L24:ReportDrawn.kt#q1dkbc");
        if (r4 != 0) goto L9;
        if (r5.getSkipping() == false) goto L9;
        r5.skipToGroupEnd();
    L14:
        ScopeUpdateScope r6 = r5.endRestartGroup();
        if (r6 == null) goto L18;
        r6.updateScope(new AnonymousClass2(r4));
        return;
    L18:
        return;
    L9:
        if (ComposerKt.isTraceInProgress() == false) goto L11;
        ComposerKt.traceEventStart(-1357012904, r4, -1, "androidx.activity.compose.ReportDrawn (ReportDrawn.kt:135)");
    L11:
        ReportDrawnWhen(AnonymousClass1.INSTANCE, r5, 6);
        if (ComposerKt.isTraceInProgress() == false) goto L14;
        ComposerKt.traceEventEnd();
        goto L14
    }

    public static final void ReportDrawnAfter(final Function1<? super Continuation<? super Unit>, ? extends Object> r4, Composer r5, final int r6) {
        Composer r7 = r5.startRestartGroup(945311272);
        ComposerKt.sourceInformation(r7, "C(ReportDrawnAfter)149@5495L7,150@5579L48,150@5537L90:ReportDrawn.kt#q1dkbc");
        if ((r6 & 6) == 0) goto L5;
        int r1 = r6;
    L11:
        if ((r1 & 3) != 2) goto L17;
        if (r7.getSkipping() == false) goto L17;
        r7.skipToGroupEnd();
    L32:
        ScopeUpdateScope r8 = r7.endRestartGroup();
        if (r8 == null) goto L43;
        r8.updateScope(new C00592(r4, r6));
        return;
    L43:
        return;
    L17:
        if (ComposerKt.isTraceInProgress() == false) goto L19;
        ComposerKt.traceEventStart(945311272, r1, -1, "androidx.activity.compose.ReportDrawnAfter (ReportDrawn.kt:148)");
    L19:
        FullyDrawnReporterOwner r0 = LocalFullyDrawnReporterOwner.INSTANCE.getCurrent(r7, 6);
        if (r0 == null) goto L37;
        FullyDrawnReporter r2 = r0.getFullyDrawnReporter();
        if (r2 == null) goto L37;
        ComposerKt.sourceInformationMarkerStart(r7, 1169985900, "CC(remember):ReportDrawn.kt#9igjgp");
        boolean r3 = r7.changedInstance(r2) | r7.changedInstance(r4);
        ReportDrawnKt$ReportDrawnAfter$1$1 r9 = r7.rememberedValue();
        if (r3 == false) goto L27;
    L28:
        r9 = new ReportDrawnKt$ReportDrawnAfter$1$1(r2, r4, null);
        r7.updateRememberedValue(r9);
    L29:
        ComposerKt.sourceInformationMarkerEnd(r7);
        EffectsKt.LaunchedEffect(r4, r2, (Function2) r9, r7, r1 & 14);
        if (ComposerKt.isTraceInProgress() == false) goto L32;
        ComposerKt.traceEventEnd();
        goto L32
    L27:
        if (r9 != Composer.Companion.getEmpty()) goto L29;
    L37:
        if (ComposerKt.isTraceInProgress() == false) goto L39;
        ComposerKt.traceEventEnd();
    L39:
        ScopeUpdateScope r10 = r7.endRestartGroup();
        if (r10 == null) goto L44;
        r10.updateScope(new ReportDrawnKt$ReportDrawnAfter$fullyDrawnReporter$1(r4, r6));
        return;
    L44:
        return;
    L5:
        if (r7.changedInstance(r4) == false) goto L7;
        int r11 = 4;
    L8:
        r1 = r11 | r6;
        goto L11
    L7:
        r11 = 2;
        goto L8
    }
}
