package androidx.compose.foundation.text.selection;

import android.app.RemoteAction;
import android.content.Context;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope_androidKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.intl.LocaleList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b\"\u0010#J \u0010$\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b&\u0010#J(\u0010'\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b)\u0010*J<\u0010-\u001a\u00020%*\u00020.2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001e2\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020%00¢\u0006\u0002\b1H\u0000¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u0004\u0018\u0001052\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001e¢\u0006\u0004\b6\u00107J?\u00108\u001a\u0004\u0018\u0001H9\"\u0004\b\u0000\u001092'\u0010:\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H90<\u0012\u0006\u0012\u0004\u0018\u00010,0;¢\u0006\u0002\b1H\u0082@¢\u0006\u0002\u0010=R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00118B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Landroidx/compose/foundation/text/selection/PlatformSelectionBehaviorsImpl;", "Landroidx/compose/foundation/text/selection/PlatformSelectionBehaviors;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "context", "Landroid/content/Context;", "selectedTextType", "Landroidx/compose/foundation/text/selection/SelectedTextType;", "localeList", "Landroidx/compose/ui/text/intl/LocaleList;", "<init>", "(Lkotlin/coroutines/CoroutineContext;Landroid/content/Context;Landroidx/compose/foundation/text/selection/SelectedTextType;Landroidx/compose/ui/text/intl/LocaleList;)V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "textClassificationSession", "Landroid/view/textclassifier/TextClassifier;", "<set-?>", "Landroidx/compose/foundation/text/selection/TextClassificationResult;", "textClassificationResult", "getTextClassificationResult", "()Landroidx/compose/foundation/text/selection/TextClassificationResult;", "setTextClassificationResult", "(Landroidx/compose/foundation/text/selection/TextClassificationResult;)V", "textClassificationResult$delegate", "Landroidx/compose/runtime/MutableState;", "androidLocalList", "Landroid/os/LocaleList;", "getAndroidLocalList", "()Landroid/os/LocaleList;", "suggestSelectionForLongPressOrDoubleClick", "Landroidx/compose/ui/text/TextRange;", "text", "", "selection", "suggestSelectionForLongPressOrDoubleClick-pYaCw-w", "(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onShowContextMenu", "", "onShowContextMenu-Sb-Bc2M", "classifyText", "textClassifier", "classifyText-M8tDOmk", "(Ljava/lang/CharSequence;JLandroid/view/textclassifier/TextClassifier;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AssistantItemKey", "", "addSmartSelectionTextContextMenuItems", "Landroidx/compose/foundation/text/contextmenu/builder/TextContextMenuBuilderScope;", "child", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "addSmartSelectionTextContextMenuItems-YmzfRxQ$foundation_release", "(Landroidx/compose/foundation/text/contextmenu/builder/TextContextMenuBuilderScope;Ljava/lang/CharSequence;JLkotlin/jvm/functions/Function1;)V", "tryGetTextClassification", "Landroid/view/textclassifier/TextClassification;", "tryGetTextClassification-FDrldGo", "(Ljava/lang/CharSequence;J)Landroid/view/textclassifier/TextClassification;", "requireTextClassificationSession", "T", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PlatformSelectionBehaviorsImpl implements PlatformSelectionBehaviors {
    public static final int $stable = 8;
    private final Object AssistantItemKey;
    private final Context context;
    private final CoroutineContext coroutineContext;
    private final LocaleList localeList;
    private final Mutex mutex;
    private final SelectedTextType selectedTextType;
    private final MutableState textClassificationResult$delegate;
    private TextClassifier textClassificationSession;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2, reason: invalid class name */
    /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2", f = "PlatformSelectionBehaviors.android.kt", i = {0, 1}, l = {351, 256, 265}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function2<TextClassifier, Continuation<? super T>, Object> $block;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ PlatformSelectionBehaviorsImpl this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: PlatformSelectionBehaviors.android.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$1", f = "PlatformSelectionBehaviors.android.kt", i = {}, l = {266}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
            final /* synthetic */ Function2<TextClassifier, Continuation<? super T>, Object> $block;
            final /* synthetic */ TextClassifier $textClassificationSession;
            int label;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(TextClassifier r1, Function2<? super TextClassifier, ? super Continuation<? super T>, ? extends Object> r2, Continuation<? super AnonymousClass1> r3) {
                this.$textClassificationSession = r1;
                this.$block = r2;
                super(2, r3);
            }

            public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
                return new AnonymousClass1(this.$textClassificationSession, this.$block, r3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                return invoke((CoroutineScope) r1, (Continuation) r2);
            }

            public final Object invoke(CoroutineScope r1, Continuation<? super T> r2) {
                return create(r1, r2).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object r4) {
                Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int r1 = this.label;
                if (r1 == 0) goto L9;
                if (r1 != 1) goto L8;
                ResultKt.throwOnFailure(r4);
                return r4;
            L8:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L9:
                ResultKt.throwOnFailure(r4);
                TextClassifier r5 = this.$textClassificationSession;
                if (r5 == null) goto L15;
                Function2<TextClassifier, Continuation<? super T>, Object> r2 = this.$block;
                this.label = 1;
                Object r3 = r2.invoke(r5, this);
                if (r3 != r0) goto L14;
                return r0;
            L14:
                return r3;
            L15:
                return null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(PlatformSelectionBehaviorsImpl r1, Function2<? super TextClassifier, ? super Continuation<? super T>, ? extends Object> r2, Continuation<? super AnonymousClass2> r3) {
            this.this$0 = r1;
            this.$block = r2;
            super(2, r3);
        }

        public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
            return new AnonymousClass2(this.this$0, this.$block, r3);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((CoroutineScope) r1, (Continuation) r2);
        }

        public final Object invoke(CoroutineScope r1, Continuation<? super T> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object r10) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L17;
            if (r1 == 1) goto L16;
            if (r1 == 2) goto L11;
            if (r1 != 3) goto L10;
            ResultKt.throwOnFailure(r10);
            return r10;
        L10:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L11:
            Mutex r2 = (Mutex) this.L$0;
            ResultKt.throwOnFailure(r10);     // Catch: Throwable -> L14
        L28:
            TextClassifier r4 = (TextClassifier) r10;     // Catch: Throwable -> L14
            Mutex r11 = r2;
        L30:
            r11.unlock(null);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 3;
            Object r9 = TimeoutKt.withTimeoutOrNull(200, new AnonymousClass1(r4, this.$block, null), (Continuation) this);
            if (r9 != r0) goto L33;
        L32:
            return r0;
        L33:
            return r9;
        L14:
            th = th;
        L36:
            r2.unlock(null);
            throw th;
        L16:
            PlatformSelectionBehaviorsImpl r3 = (PlatformSelectionBehaviorsImpl) this.L$1;
            Mutex r5 = (Mutex) this.L$0;
            ResultKt.throwOnFailure(r10);
            r11 = r5;
        L40:
            r4 = PlatformSelectionBehaviorsImpl.access$getTextClassificationSession$p(r3);     // Catch: Throwable -> L34
            if (r4 != null) goto L23;
        L24:
            PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$textClassificationSession$1$1 r6 = new PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$textClassificationSession$1$1(r3, null);     // Catch: Throwable -> L34
            this.L$0 = r11;     // Catch: Throwable -> L34
            this.L$1 = null;     // Catch: Throwable -> L34
            this.label = 2;     // Catch: Throwable -> L34
            Object r7 = TimeoutKt.withTimeoutOrNull(300, r6, this);     // Catch: Throwable -> L34
            if (r7 == r0) goto L32;
            r2 = r11;
            r10 = r7;
            goto L28
        L23:
            if (r4.isDestroyed() == false) goto L30;
        L34:
            th = th;
            r2 = r11;
            goto L36
        L17:
            ResultKt.throwOnFailure(r10);
            r11 = PlatformSelectionBehaviorsImpl.access$getMutex$p(this.this$0);
            r3 = this.this$0;
            this.L$0 = r11;
            this.L$1 = r3;
            this.label = 1;
            if (r11.lock(null, (Continuation) this) != r0) goto L40;
            goto L32
        }
    }

    static {
    }

    /* JADX INFO: renamed from: access$classifyText-M8tDOmk, reason: not valid java name */
    public static final /* synthetic */ Object m2049access$classifyTextM8tDOmk(PlatformSelectionBehaviorsImpl r0, CharSequence r1, long r2, TextClassifier r4, Continuation r5) {
        return r0.m2050classifyTextM8tDOmk(r1, r2, r4, r5);
    }

    public static final /* synthetic */ android.os.LocaleList access$getAndroidLocalList(PlatformSelectionBehaviorsImpl r0) {
        return r0.getAndroidLocalList();
    }

    public static final /* synthetic */ Context access$getContext$p(PlatformSelectionBehaviorsImpl r0) {
        return r0.context;
    }

    public static final /* synthetic */ Mutex access$getMutex$p(PlatformSelectionBehaviorsImpl r0) {
        return r0.mutex;
    }

    public static final /* synthetic */ SelectedTextType access$getSelectedTextType$p(PlatformSelectionBehaviorsImpl r0) {
        return r0.selectedTextType;
    }

    public static final /* synthetic */ TextClassifier access$getTextClassificationSession$p(PlatformSelectionBehaviorsImpl r0) {
        return r0.textClassificationSession;
    }

    public static final /* synthetic */ Object access$requireTextClassificationSession(PlatformSelectionBehaviorsImpl r0, Function2 r1, Continuation r2) {
        return r0.requireTextClassificationSession(r1, r2);
    }

    public static final /* synthetic */ void access$setTextClassificationResult(PlatformSelectionBehaviorsImpl r0, TextClassificationResult r1) {
        r0.setTextClassificationResult(r1);
    }

    public static final /* synthetic */ void access$setTextClassificationSession$p(PlatformSelectionBehaviorsImpl r0, TextClassifier r1) {
        r0.textClassificationSession = r1;
    }

    public PlatformSelectionBehaviorsImpl(CoroutineContext r1, Context r2, SelectedTextType r3, LocaleList r4) {
        this.coroutineContext = r1;
        this.context = r2;
        this.selectedTextType = r3;
        this.localeList = r4;
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        this.textClassificationResult$delegate = SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.AssistantItemKey = new Object();
    }

    private final TextClassificationResult getTextClassificationResult() {
        return (TextClassificationResult) this.textClassificationResult$delegate.getValue();
    }

    private final void setTextClassificationResult(TextClassificationResult r1) {
        this.textClassificationResult$delegate.setValue(r1);
    }

    private final android.os.LocaleList getAndroidLocalList() {
        LocaleList r3 = this.localeList;
        if (r3 == null) goto L9;
        android.os.LocaleList r4 = TextClassifierHelperMethods.INSTANCE.toAndroidLocaleList(r3);
        if (r4 == null) goto L9;
        return r4;
    L9:
        return new android.os.LocaleList(new Locale[]{androidx.compose.ui.text.intl.Locale.Companion.getCurrent().getPlatformLocale()});
    }

    @Override // androidx.compose.foundation.text.selection.PlatformSelectionBehaviors
    /* JADX INFO: renamed from: suggestSelectionForLongPressOrDoubleClick-pYaCw-w */
    public Object mo2048suggestSelectionForLongPressOrDoubleClickpYaCww(CharSequence r7, long r8, Continuation<? super TextRange> r10) {
        if (r7.length() != 0) goto L6;
        return null;
    L6:
        if (TextRange.getCollapsed-impl(r8) == false) goto L10;
        return null;
    L10:
        return requireTextClassificationSession(new PlatformSelectionBehaviorsImpl$suggestSelectionForLongPressOrDoubleClick$2(r7, r8, this, null), r10);
    }

    @Override // androidx.compose.foundation.text.selection.PlatformSelectionBehaviors
    /* JADX INFO: renamed from: onShowContextMenu-Sb-Bc2M */
    public Object mo2047onShowContextMenuSbBc2M(CharSequence r7, long r8, Continuation<? super Unit> r10) {
        if (r7.length() == 0) goto L8;
        if (TextRange.getCollapsed-impl(r8) == true) goto L8;
        return requireTextClassificationSession(new PlatformSelectionBehaviorsImpl$onShowContextMenu$2(this, r7, r8, null), r10);
    L8:
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: classifyText-M8tDOmk, reason: not valid java name */
    private final Object m2050classifyTextM8tDOmk(CharSequence r21, long r22, TextClassifier r24, Continuation<? super Unit> r25) {
        if ((r25 instanceof PlatformSelectionBehaviorsImpl$classifyText$1) == false) goto L7;
        PlatformSelectionBehaviorsImpl$classifyText$1 r2 = (PlatformSelectionBehaviorsImpl$classifyText$1) r25;
        if ((r2.label & Integer.MIN_VALUE) == 0) goto L7;
        r2.label -= Integer.MIN_VALUE;
    L8:
        Object r1 = r2.result;
        Object r3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r4 = r2.label;
        if (r4 == 0) goto L17;
        if (r4 == 1) goto L16;
        if (r4 != 2) goto L15;
        long r5 = r2.J$0;
        Mutex r6 = (Mutex) r2.L$2;
        TextClassification r7 = (TextClassification) r2.L$1;
        CharSequence r8 = (CharSequence) r2.L$0;
        ResultKt.throwOnFailure(r1);
        CharSequence r13 = r8;
        long r14 = r5;
    L42:
        setTextClassificationResult(new TextClassificationResult(r13, r14, r7, null));     // Catch: Throwable -> L36
        Unit r0 = Unit.INSTANCE;     // Catch: Throwable -> L36
        r6.unlock(null);
        return Unit.INSTANCE;
    L36:
        th = move-exception;
        r6.unlock(null);
        throw th;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        long r9 = r2.J$0;
        Mutex r10 = (Mutex) r2.L$2;
        TextClassifier r11 = (TextClassifier) r2.L$1;
        CharSequence r12 = (CharSequence) r2.L$0;
        ResultKt.throwOnFailure(r1);
    L44:
        TextClassificationResult r15 = getTextClassificationResult();     // Catch: Throwable -> L39
        if (r15 != null) goto L24;
    L28:
        Unit r16 = Unit.INSTANCE;     // Catch: Throwable -> L39
        r10.unlock(null);
        r7 = r11.classifyText(new TextClassification.Request.Builder(r12, TextRange.getMin-impl(r9), TextRange.getMax-impl(r9)).setDefaultLocales(getAndroidLocalList()).build());
        Mutex r17 = this.mutex;
        r2.L$0 = r12;
        r2.L$1 = r7;
        r2.L$2 = r17;
        r2.J$0 = r9;
        r2.label = 2;
        if (r17.lock(null, r2) != r3) goto L32;
    L31:
        return r3;
    L32:
        r6 = r17;
        r14 = r9;
        r13 = r12;
        goto L42
    L24:
        if (PlatformSelectionBehaviors_androidKt.m2054access$canReuseh5sm0ck(r15, r12, r9) != true) goto L28;
        Unit r18 = Unit.INSTANCE;     // Catch: Throwable -> L39
        r10.unlock(null);
        return r18;
    L39:
        th = move-exception;
        r10.unlock(null);
        throw th;
    L17:
        ResultKt.throwOnFailure(r1);
        r10 = this.mutex;
        r2.L$0 = r21;
        r2.L$1 = r24;
        r2.L$2 = r10;
        r2.J$0 = r22;
        r2.label = 1;
        if (r10.lock(null, r2) == r3) goto L31;
        r11 = r24;
        r9 = r22;
        r12 = r21;
    L7:
        r2 = new PlatformSelectionBehaviorsImpl$classifyText$1(this, r25);
        goto L8
    }

    /* JADX INFO: renamed from: addSmartSelectionTextContextMenuItems-YmzfRxQ$foundation_release, reason: not valid java name */
    public final void m2051addSmartSelectionTextContextMenuItemsYmzfRxQ$foundation_release(TextContextMenuBuilderScope r2, CharSequence r3, long r4, Function1<? super TextContextMenuBuilderScope, Unit> r6) {
        TextClassification r5 = m2052tryGetTextClassificationFDrldGo(r3, r4);
        if (r5 != null) goto L6;
        r6.invoke(r2);
        return;
    L6:
        int r7 = 0;
        if (r5.getActions().isEmpty() == true) goto L10;
        TextContextMenuBuilderScope_androidKt.textClassificationItem(r2, this.AssistantItemKey, r5, 0);
    L12:
        r6.invoke(r2);
        List<RemoteAction> r8 = r5.getActions();
        int r9 = r8.size();
    L13:
        if (r7 >= r9) goto L18;
        RemoteAction r0 = r8.get(r7);
        if (r7 <= 0) goto L17;
        TextContextMenuBuilderScope_androidKt.textClassificationItem(r2, this.AssistantItemKey, r5, r7);
    L17:
        r7 = r7 + 1;
        goto L13
    L18:
        return;
    L10:
        if (TextClassifierHelperMethods.INSTANCE.hasLegacyAssistItem$foundation_release(r5) == false) goto L12;
        TextContextMenuBuilderScope_androidKt.textClassificationItem(r2, this.AssistantItemKey, r5, -1);
        goto L12
    }

    /* JADX INFO: renamed from: tryGetTextClassification-FDrldGo, reason: not valid java name */
    public final TextClassification m2052tryGetTextClassificationFDrldGo(CharSequence r4, long r5) {
        if (Mutex.DefaultImpls.tryLock$default(this.mutex, null, 1, null) == true) goto L5;
        return null;
    L5:
        TextClassificationResult r0 = getTextClassificationResult();
        if (r0 != null) goto L8;
    L10:
        TextClassification r6 = null;
    L11:
        Mutex.DefaultImpls.unlock$default(this.mutex, null, 1, null);
        return r6;
    L8:
        if (PlatformSelectionBehaviors_androidKt.m2054access$canReuseh5sm0ck(r0, r4, r5) != true) goto L10;
        r6 = r0.getTextClassification();
        goto L11
    }

    private final <T> Object requireTextClassificationSession(Function2<? super TextClassifier, ? super Continuation<? super T>, ? extends Object> r4, Continuation<? super T> r5) {
        return BuildersKt.withContext(this.coroutineContext, new AnonymousClass2(this, r4, null), r5);
    }
}
