package androidx.compose.foundation.text;

import android.os.Trace;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.text.ParagraphIntrinsicsKt;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BasicText.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u001a%\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001¢\u0006\u0002\u0010\r\u001a;\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0014\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0018\u00010\u0010H\u0001¢\u0006\u0002\u0010\u0013\u001a\u0010\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u0015H\u0000\"\u0019\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0014\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000\"\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001a\"\u001a\u0010\u001b\u001a\u00020\u00198@X\u0081\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"LocalBackgroundTextMeasurementExecutor", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Ljava/util/concurrent/Executor;", "getLocalBackgroundTextMeasurementExecutor", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "BackgroundTextMeasurement", "", "text", "", "style", "Landroidx/compose/ui/text/TextStyle;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/text/AnnotatedString;", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "PrefetchTextMinimumCoreCount", "", "MinTextLengthThreshold", "MaxTextLengthThreshold", "backingCoreCountSatisfactory", "", "Ljava/lang/Boolean;", "coreCountSatisfactory", "getCoreCountSatisfactory$annotations", "()V", "getCoreCountSatisfactory", "()Z", "shouldPrefetch", "textLength", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BasicText_androidKt {
    private static final ProvidableCompositionLocal<Executor> LocalBackgroundTextMeasurementExecutor = null;
    private static final int MaxTextLengthThreshold = 1000;
    private static final int MinTextLengthThreshold = 8;
    private static final int PrefetchTextMinimumCoreCount = 4;
    private static Boolean backingCoreCountSatisfactory;

    /* JADX INFO: renamed from: $r8$lambda$-joOl_A_R6rsTzYiFO2GHQpQHTw, reason: not valid java name */
    public static /* synthetic */ void m1498$r8$lambda$joOl_A_R6rsTzYiFO2GHQpQHTw(TextStyle r0, LayoutDirection r1, String r2, Density r3, FontFamily.Resolver r4) {
        BackgroundTextMeasurement$lambda$4$lambda$3(r0, r1, r2, r3, r4);
    }

    /* JADX INFO: renamed from: $r8$lambda$a-GtnfOuIgNmV5GuYCulnW0j6uc, reason: not valid java name */
    public static /* synthetic */ Executor m1499$r8$lambda$aGtnfOuIgNmV5GuYCulnW0j6uc() {
        return LocalBackgroundTextMeasurementExecutor$lambda$0();
    }

    public static /* synthetic */ void $r8$lambda$cceClJkQPIfZwhmaZLwkOtFseeU(TextStyle r0, LayoutDirection r1, List r2, AnnotatedString r3, Density r4, FontFamily.Resolver r5) {
        BackgroundTextMeasurement$lambda$8$lambda$7(r0, r1, r2, r3, r4, r5);
    }

    private static final Executor LocalBackgroundTextMeasurementExecutor$lambda$0() {
        return null;
    }

    public static /* synthetic */ void getCoreCountSatisfactory$annotations() {
    }

    static {
        LocalBackgroundTextMeasurementExecutor = CompositionLocalKt.staticCompositionLocalOf(new BasicText_androidKt$$ExternalSyntheticLambda1());
    }

    public static final ProvidableCompositionLocal<Executor> getLocalBackgroundTextMeasurementExecutor() {
        return LocalBackgroundTextMeasurementExecutor;
    }

    public static final void BackgroundTextMeasurement(final String r10, final TextStyle r11, final FontFamily.Resolver r12, Composer r13, int r14) {
        ComposerKt.sourceInformationMarkerStart(r13, 1589371739, "C(BackgroundTextMeasurement)N(text,style,fontFamilyResolver)69@3215L7:BasicText.android.kt#423gt5");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(1589371739, r14, -1, "androidx.compose.foundation.text.BackgroundTextMeasurement (BasicText.android.kt:68)");
    L5:
        CompositionLocal r0 = LocalBackgroundTextMeasurementExecutor;
        ComposerKt.sourceInformationMarkerStart(r13, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r1 = r13.consume(r0);
        ComposerKt.sourceInformationMarkerEnd(r13);
        Executor r2 = (Executor) r1;
        if (r2 != null) goto L8;
    L32:
        r13.startReplaceGroup(1255196839);
        r13.endReplaceGroup();
    L34:
        if (ComposerKt.isTraceInProgress() == false) goto L36;
        ComposerKt.traceEventEnd();
    L36:
        ComposerKt.sourceInformationMarkerEnd(r13);
        return;
    L8:
        if (shouldPrefetch(r10.length()) == false) goto L32;
        r13.startReplaceGroup(1254328095);
        ComposerKt.sourceInformation(r13, "71@3333L7,72@3376L7,75@3428L699");
        CompositionLocal r3 = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(r13, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r4 = r13.consume(r3);
        ComposerKt.sourceInformationMarkerEnd(r13);
        final Enum r6 = (LayoutDirection) r4;
        CompositionLocal r5 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r13, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r7 = r13.consume(r5);
        ComposerKt.sourceInformationMarkerEnd(r13);
        final Density r8 = (Density) r7;
        ComposerKt.sourceInformationMarkerStart(r13, -1622101258, "CC(remember):BasicText.android.kt#9igjgp");     // Catch: RejectedExecutionException -> L38
        boolean r9 = false;
        if (((r14 & 112) ^ 48) <= 32) goto L15;
        if (r13.changed(r11) == false) goto L15;
    L16:
        boolean r15 = true;
    L18:
        boolean r16 = r15 | r13.changed(r6.ordinal());     // Catch: RejectedExecutionException -> L38
        if (((r14 & 14) ^ 6) <= 4) goto L23;
        if (r13.changed(r10) == false) goto L23;
    L24:
        r9 = true;
    L25:
        boolean r17 = ((r16 | r9) | r13.changed(r8)) | r13.changedInstance(r12);     // Catch: RejectedExecutionException -> L38
        Object r18 = r13.rememberedValue();     // Catch: RejectedExecutionException -> L38
        if (r17 == false) goto L28;
    L29:
        Runnable r19 = new BasicText_androidKt$$ExternalSyntheticLambda2(r11, r6, r10, r8, r12);     // Catch: RejectedExecutionException -> L38
        r13.updateRememberedValue(r19);     // Catch: RejectedExecutionException -> L38
        r18 = r19;
    L30:
        ComposerKt.sourceInformationMarkerEnd(r13);     // Catch: RejectedExecutionException -> L38
        r2.execute((Runnable) r18);     // Catch: RejectedExecutionException -> L38
        goto L31
    L28:
        if (r18 != Composer.Companion.getEmpty()) goto L30;
    L23:
        if ((r14 & 6) != 4) goto L25;
    L15:
        if ((r14 & 48) == 32) goto L16;
        r15 = false;
    L31:
        r13.endReplaceGroup();
        goto L34
    }

    private static final void BackgroundTextMeasurement$lambda$4$lambda$3(TextStyle r12, LayoutDirection r13, String r14, Density r15, FontFamily.Resolver r16) {
        Trace.beginSection("BackgroundTextMeasurement");
        Snapshot r1 = Snapshot.Companion.takeMutableSnapshot$default(Snapshot.Companion, null, null, 3, null);     // Catch: Throwable -> L21
        Snapshot r2 = r1;     // Catch: Throwable -> L14
        Snapshot r3 = r2.makeCurrent();     // Catch: Throwable -> L14
        ParagraphIntrinsicsKt.ParagraphIntrinsics$default(r14, TextStyleKt.resolveDefaults(r12, r13), CollectionsKt.emptyList(), r15, r16, null, 32, null).getMaxIntrinsicWidth();     // Catch: Throwable -> L10
        Unit r17 = Unit.INSTANCE;     // Catch: Throwable -> L10
        r2.restoreCurrent(r3);     // Catch: Throwable -> L14
        r1.apply().check();     // Catch: Throwable -> L21
        r1.dispose();     // Catch: Throwable -> L21
        Unit r18 = Unit.INSTANCE;     // Catch: Throwable -> L21
        Trace.endSection();
        return;
    L10:
        th = move-exception;
        r2.restoreCurrent(r3);     // Catch: Throwable -> L14
        throw th;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        r1.dispose();     // Catch: Throwable -> L21
        throw th;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        Trace.endSection();
        throw th;
    }

    public static final void BackgroundTextMeasurement(final AnnotatedString r13, final TextStyle r14, final FontFamily.Resolver r15, final List<AnnotatedString.Range<Placeholder>> r16, Composer r17, int r18) {
        ComposerKt.sourceInformationMarkerStart(r17, -650368117, "C(BackgroundTextMeasurement)N(text,style,fontFamilyResolver,placeholders)103@4490L7:BasicText.android.kt#423gt5");
        if (ComposerKt.isTraceInProgress() == false) goto L5;
        ComposerKt.traceEventStart(-650368117, r18, -1, "androidx.compose.foundation.text.BackgroundTextMeasurement (BasicText.android.kt:102)");
    L5:
        CompositionLocal r2 = LocalBackgroundTextMeasurementExecutor;
        ComposerKt.sourceInformationMarkerStart(r17, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r3 = r17.consume(r2);
        ComposerKt.sourceInformationMarkerEnd(r17);
        Executor r4 = (Executor) r3;
        if (r4 != null) goto L8;
    L32:
        r17.startReplaceGroup(-517807721);
        r17.endReplaceGroup();
    L34:
        if (ComposerKt.isTraceInProgress() == false) goto L36;
        ComposerKt.traceEventEnd();
    L36:
        ComposerKt.sourceInformationMarkerEnd(r17);
        return;
    L8:
        if (shouldPrefetch(r13.length()) == false) goto L32;
        r17.startReplaceGroup(-518708178);
        ComposerKt.sourceInformation(r17, "105@4608L7,106@4651L7,109@4703L732");
        CompositionLocal r5 = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(r17, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r6 = r17.consume(r5);
        ComposerKt.sourceInformationMarkerEnd(r17);
        final Enum r8 = (LayoutDirection) r6;
        CompositionLocal r7 = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(r17, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object r9 = r17.consume(r7);
        ComposerKt.sourceInformationMarkerEnd(r17);
        final Density r11 = (Density) r9;
        ComposerKt.sourceInformationMarkerStart(r17, 2061481991, "CC(remember):BasicText.android.kt#9igjgp");     // Catch: RejectedExecutionException -> L38
        boolean r10 = false;
        if (((r18 & 112) ^ 48) <= 32) goto L15;
        if (r17.changed(r14) == false) goto L15;
    L16:
        boolean r12 = true;
    L18:
        boolean r19 = (r12 | r17.changed(r8.ordinal())) | r17.changedInstance(r16);     // Catch: RejectedExecutionException -> L38
        if (((r18 & 14) ^ 6) <= 4) goto L23;
        if (r17.changed(r13) == false) goto L23;
    L24:
        r10 = true;
    L25:
        boolean r1 = ((r19 | r10) | r17.changed(r11)) | r17.changedInstance(r15);     // Catch: RejectedExecutionException -> L38
        Object r20 = r17.rememberedValue();     // Catch: RejectedExecutionException -> L38
        if (r1 == false) goto L28;
    L29:
        Runnable r21 = new BasicText_androidKt$$ExternalSyntheticLambda0(r14, r8, r16, r13, r11, r15);     // Catch: RejectedExecutionException -> L38
        r17.updateRememberedValue(r21);     // Catch: RejectedExecutionException -> L38
        r20 = r21;
    L30:
        ComposerKt.sourceInformationMarkerEnd(r17);     // Catch: RejectedExecutionException -> L38
        r4.execute((Runnable) r20);     // Catch: RejectedExecutionException -> L38
        goto L31
    L28:
        if (r20 != Composer.Companion.getEmpty()) goto L30;
    L23:
        if ((r18 & 6) != 4) goto L25;
    L15:
        if ((r18 & 48) == 32) goto L16;
        r12 = false;
    L31:
        r17.endReplaceGroup();
        goto L34
    }

    private static final void BackgroundTextMeasurement$lambda$8$lambda$7(TextStyle r5, LayoutDirection r6, List r7, AnnotatedString r8, Density r9, FontFamily.Resolver r10) {
        Trace.beginSection("BackgroundTextMeasurement");
        Snapshot r1 = Snapshot.Companion.takeMutableSnapshot$default(Snapshot.Companion, null, null, 3, null);     // Catch: Throwable -> L24
        Snapshot r2 = r1;     // Catch: Throwable -> L17
        Snapshot r3 = r2.makeCurrent();     // Catch: Throwable -> L17
        TextStyle r11 = TextStyleKt.resolveDefaults(r5, r6);     // Catch: Throwable -> L13
        if (r7 != null) goto L8;
        r7 = CollectionsKt.emptyList();     // Catch: Throwable -> L13
    L8:
        new MultiParagraphIntrinsics(r8, r11, r7, r9, r10).getMaxIntrinsicWidth();     // Catch: Throwable -> L13
        Unit r12 = Unit.INSTANCE;     // Catch: Throwable -> L13
        r2.restoreCurrent(r3);     // Catch: Throwable -> L17
        r1.apply().check();     // Catch: Throwable -> L24
        r1.dispose();     // Catch: Throwable -> L24
        Unit r13 = Unit.INSTANCE;     // Catch: Throwable -> L24
        Trace.endSection();
        return;
    L13:
        th = move-exception;
        r2.restoreCurrent(r3);     // Catch: Throwable -> L17
        throw th;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        r1.dispose();     // Catch: Throwable -> L24
        throw th;     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        Trace.endSection();
        throw th;
    }

    public static final boolean getCoreCountSatisfactory() {
        if (backingCoreCountSatisfactory == null) goto L5;
    L9:
        Boolean r0 = backingCoreCountSatisfactory;
        Intrinsics.checkNotNull(r0);
        return r0.booleanValue();
    L5:
        if (Runtime.getRuntime().availableProcessors() < 4) goto L7;
        boolean r1 = true;
    L8:
        backingCoreCountSatisfactory = Boolean.valueOf(r1);
        goto L9
    L7:
        r1 = false;
        goto L8
    }

    public static final boolean shouldPrefetch(int r1) {
        if (r1 >= 8) goto L5;
        return false;
    L5:
        if (r1 < 1000) goto L7;
        return false;
    L7:
        if (getCoreCountSatisfactory() == false) goto L13;
        return true;
    L13:
        return false;
    }
}
