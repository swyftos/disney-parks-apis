package androidx.compose.foundation.text.selection;

import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroidx/compose/ui/text/TextRange;", "Landroid/view/textclassifier/TextClassifier;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2", f = "PlatformSelectionBehaviors.android.kt", i = {0, 0, 0, 1}, l = {351, 158}, m = "invokeSuspend", n = {"suggestedSelection", "$this$withLock_u24default$iv", "newSelection", "newSelection"}, s = {"L$0", "L$1", "J$0", "J$0"})
final class PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2 extends SuspendLambda implements Function2<TextClassifier, Continuation<? super TextRange>, Object> {
    final /* synthetic */ long $selection;
    final /* synthetic */ CharSequence $text;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ PlatformSelectionBehaviorsImpl this$0;

    PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2(CharSequence r1, long r2, PlatformSelectionBehaviorsImpl r4, Continuation<? super PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2> r5) {
        this.$text = r1;
        this.$selection = r2;
        this.this$0 = r4;
        super(2, r5);
    }

    public final Continuation<Unit> create(Object r7, Continuation<?> r8) {
        Continuation<Unit> r0 = new PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2(this.$text, this.$selection, this.this$0, r8);
        r0.L$0 = r7;
        return r0;
    }

    public final Object invoke(TextClassifier r1, Continuation<? super TextRange> r2) {
        return create(r1, r2).invokeSuspend(Unit.INSTANCE);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((TextClassifier) r1, (Continuation) r2);
    }

    public final Object invokeSuspend(Object r12) {
        Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r1 = this.label;
        if (r1 == 0) goto L11;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        long r2 = this.J$0;
        ResultKt.throwOnFailure(r12);
    L26:
        long r5 = r2;
    L28:
        return TextRange.box-impl(r5);
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        long r3 = this.J$0;
        CharSequence r4 = (CharSequence) this.L$3;
        PlatformSelectionBehaviorsImpl r6 = (PlatformSelectionBehaviorsImpl) this.L$2;
        Mutex r7 = (Mutex) this.L$1;
        TextSelection r11 = (TextSelection) this.L$0;
        ResultKt.throwOnFailure(r12);
        Mutex r13 = r7;
        r5 = r3;
        PlatformSelectionBehaviorsImpl r8 = r6;
    L10:
        CharSequence r9 = r4;
        TextClassification r10 = r11.getTextClassification();     // Catch: Throwable -> L19
        Intrinsics.checkNotNull(r10);     // Catch: Throwable -> L19
        PlatformSelectionBehaviorsImpl.access$setTextClassificationResult(r8, new TextClassificationResult(r9, r5, r10, null));     // Catch: Throwable -> L19
        Unit r14 = Unit.INSTANCE;     // Catch: Throwable -> L19
        r13.unlock(null);
    L19:
        th = move-exception;
        r13.unlock(null);
        throw th;
    L11:
        ResultKt.throwOnFailure(r12);
        TextClassifier r15 = (TextClassifier) this.L$0;
        TextSelection.Request.Builder r16 = new TextSelection.Request.Builder(this.$text, TextRange.getMin-impl(this.$selection), TextRange.getMax-impl(this.$selection)).setDefaultLocales(PlatformSelectionBehaviorsImpl.access$getAndroidLocalList(this.this$0));
        r16.setIncludeTextClassification(true);
        TextSelection r17 = r15.suggestSelection(r16.build());
        long r18 = TextRangeKt.TextRange(r17.getSelectionStartIndex(), r17.getSelectionEndIndex());
        if (r17.getTextClassification() == null) goto L22;
        Mutex r19 = PlatformSelectionBehaviorsImpl.access$getMutex$p(this.this$0);
        r8 = this.this$0;
        r4 = this.$text;
        this.L$0 = r17;
        this.L$1 = r19;
        this.L$2 = r8;
        this.L$3 = r4;
        this.J$0 = r18;
        this.label = 1;
        if (r19.lock(null, (Continuation) this) == r0) goto L24;
        r11 = r17;
        r13 = r19;
        r5 = r18;
    L24:
        return r0;
    L22:
        this.J$0 = r18;
        this.label = 2;
        if (PlatformSelectionBehaviorsImpl.m2049access$classifyTextM8tDOmk(this.this$0, this.$text, r18, r15, (Continuation) this) == r0) goto L24;
        r2 = r18;
        goto L26
    }
}
