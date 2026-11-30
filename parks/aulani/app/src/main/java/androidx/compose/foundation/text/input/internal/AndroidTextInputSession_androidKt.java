package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.foundation.content.internal.ReceiveContentConfiguration;
import androidx.compose.foundation.text.input.TextFieldCharSequence;
import androidx.compose.ui.platform.PlatformTextInputSession;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\u001az\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00122\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00162\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0080@¢\u0006\u0002\u0010\u001b\u001a|\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00122\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00162\u0006\u0010\u001c\u001a\u00020\u001d2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0081@¢\u0006\u0002\u0010\u001e\u001a \u0010\"\u001a\u00020\u00142\b\b\u0002\u0010#\u001a\u00020\u00052\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0016H\u0002\"\u0016\u0010\u0000\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!¨\u0006%"}, d2 = {"TIA_DEBUG", "", "getTIA_DEBUG$annotations", "()V", "TIA_TAG", "", "platformSpecificTextInputSession", "", "Landroidx/compose/ui/platform/PlatformTextInputSession;", "state", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "layoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "receiveContentConfiguration", "Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "onImeAction", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/ImeAction;", "", "updateSelectionState", "Lkotlin/Function0;", "stylusHandwritingTrigger", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "(Landroidx/compose/ui/platform/PlatformTextInputSession;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/text/input/ImeOptions;Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/flow/MutableSharedFlow;Landroidx/compose/ui/platform/ViewConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "composeImm", "Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManager;", "(Landroidx/compose/ui/platform/PlatformTextInputSession;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/text/input/ImeOptions;Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/text/input/internal/ComposeInputMethodManager;Lkotlinx/coroutines/flow/MutableSharedFlow;Landroidx/compose/ui/platform/ViewConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ALL_MIME_TYPES", "", "[Ljava/lang/String;", "logDebug", "tag", "content", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AndroidTextInputSession_androidKt {
    private static final String[] ALL_MIME_TYPES = null;
    public static final boolean TIA_DEBUG = false;
    private static final String TIA_TAG = "AndroidTextInputSession";

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt", f = "AndroidTextInputSession.android.kt", i = {}, l = {59}, m = "platformSpecificTextInputSession", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r11) {
            this.result = r11;
            this.label |= Integer.MIN_VALUE;
            return AndroidTextInputSession_androidKt.platformSpecificTextInputSession(null, null, null, null, null, null, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt", f = "AndroidTextInputSession.android.kt", i = {}, l = {84}, m = "platformSpecificTextInputSession", n = {}, s = {})
    static final class AnonymousClass2 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r12) {
            this.result = r12;
            this.label |= Integer.MIN_VALUE;
            return AndroidTextInputSession_androidKt.platformSpecificTextInputSession(null, null, null, null, null, null, null, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3", f = "AndroidTextInputSession.android.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<?>, Object> {
        final /* synthetic */ ComposeInputMethodManager $composeImm;
        final /* synthetic */ ImeOptions $imeOptions;
        final /* synthetic */ TextLayoutState $layoutState;
        final /* synthetic */ Function1<ImeAction, Unit> $onImeAction;
        final /* synthetic */ ReceiveContentConfiguration $receiveContentConfiguration;
        final /* synthetic */ TransformedTextFieldState $state;
        final /* synthetic */ MutableSharedFlow<Unit> $stylusHandwritingTrigger;
        final /* synthetic */ PlatformTextInputSession $this_platformSpecificTextInputSession;
        final /* synthetic */ Function0<Unit> $updateSelectionState;
        final /* synthetic */ ViewConfiguration $viewConfiguration;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidTextInputSession.android.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1", f = "AndroidTextInputSession.android.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ComposeInputMethodManager $composeImm;
            final /* synthetic */ TransformedTextFieldState $state;
            int label;

            /* JADX INFO: renamed from: $r8$lambda$WK59DMA0-F7t5oWVA373yBMEUzg, reason: not valid java name */
            public static /* synthetic */ void m1754$r8$lambda$WK59DMA0F7t5oWVA373yBMEUzg(ComposeInputMethodManager r0, TextFieldCharSequence r1, TextFieldCharSequence r2, boolean r3) {
                invokeSuspend$lambda$0(r0, r1, r2, r3);
            }

            AnonymousClass1(TransformedTextFieldState r1, ComposeInputMethodManager r2, Continuation<? super AnonymousClass1> r3) {
                this.$state = r1;
                this.$composeImm = r2;
                super(2, r3);
            }

            public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
                return new AnonymousClass1(this.$state, this.$composeImm, r3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                return invoke((CoroutineScope) r1, (Continuation) r2);
            }

            public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
                return create(r1, r2).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object r5) {
                Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int r1 = this.label;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L6;
                ResultKt.throwOnFailure(r5);
            L12:
                throw new KotlinNothingValueException();
            L6:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                ResultKt.throwOnFailure(r5);
                TransformedTextFieldState r6 = this.$state;
                final ComposeInputMethodManager r2 = this.$composeImm;
                this.label = 1;
                if (r6.collectImeNotifications(new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1$$ExternalSyntheticLambda0(r2), (Continuation) this) != r0) goto L12;
                return r0;
            }

            private static final void invokeSuspend$lambda$0(ComposeInputMethodManager r4, TextFieldCharSequence r5, TextFieldCharSequence r6, boolean r7) {
                long r0 = r5.m1720getSelectiond9O1mEE();
                TextRange r8 = r5.m1719getCompositionMzsxiRA();
                long r2 = r6.m1720getSelectiond9O1mEE();
                TextRange r9 = r6.m1719getCompositionMzsxiRA();
                if (r7 == false) goto L7;
                r4.restartInput();
                return;
            L7:
                if (TextRange.equals-impl0(r0, r2) == true) goto L9;
            L12:
                int r10 = TextRange.getMin-impl(r2);
                int r11 = TextRange.getMax-impl(r2);
                int r1 = -1;
                if (r9 == null) goto L15;
                int r3 = TextRange.getMin-impl(r9.unbox-impl());
            L16:
                if (r9 == null) goto L18;
                r1 = TextRange.getMax-impl(r9.unbox-impl());
            L18:
                r4.updateSelection(r10, r11, r3, r1);
                return;
            L15:
                r3 = -1;
                goto L16
            L9:
                if (Intrinsics.areEqual(r8, r9) == false) goto L12;
            }
        }

        public static /* synthetic */ String $r8$lambda$KmrSvEYBYR_faary2TKvgmIuBMs(TransformedTextFieldState r0) {
            return invokeSuspend$lambda$3$lambda$1(r0);
        }

        public static /* synthetic */ InputConnection $r8$lambda$p8_szXYdFNkX38v2wicpmnSMTX4(TransformedTextFieldState r0, ImeOptions r1, ReceiveContentConfiguration r2, ComposeInputMethodManager r3, Function1 r4, CursorAnchorInfoController r5, TextLayoutState r6, Function0 r7, ViewConfiguration r8, EditorInfo r9) {
            return invokeSuspend$lambda$3(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
        }

        AnonymousClass3(MutableSharedFlow<Unit> r1, TransformedTextFieldState r2, TextLayoutState r3, ComposeInputMethodManager r4, PlatformTextInputSession r5, ImeOptions r6, ReceiveContentConfiguration r7, Function1<? super ImeAction, Unit> r8, Function0<Unit> r9, ViewConfiguration r10, Continuation<? super AnonymousClass3> r11) {
            this.$stylusHandwritingTrigger = r1;
            this.$state = r2;
            this.$layoutState = r3;
            this.$composeImm = r4;
            this.$this_platformSpecificTextInputSession = r5;
            this.$imeOptions = r6;
            this.$receiveContentConfiguration = r7;
            this.$onImeAction = r8;
            this.$updateSelectionState = r9;
            this.$viewConfiguration = r10;
            super(2, r11);
        }

        public final Continuation<Unit> create(Object r13, Continuation<?> r14) {
            Continuation<Unit> r0 = new AnonymousClass3(this.$stylusHandwritingTrigger, this.$state, this.$layoutState, this.$composeImm, this.$this_platformSpecificTextInputSession, this.$imeOptions, this.$receiveContentConfiguration, this.$onImeAction, this.$updateSelectionState, this.$viewConfiguration, r14);
            r0.L$0 = r13;
            return r0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((CoroutineScope) r1, (Continuation) r2);
        }

        public final Object invoke(CoroutineScope r1, Continuation<?> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object r15) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L6;
            ResultKt.throwOnFailure(r15);
        L15:
            throw new KotlinNothingValueException();
        L6:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.throwOnFailure(r15);
            CoroutineScope r3 = (CoroutineScope) this.L$0;
            BuildersKt.launch$default(r3, null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(this.$state, this.$composeImm, null), 1, null);
            MutableSharedFlow<Unit> r16 = this.$stylusHandwritingTrigger;
            if (r16 == null) goto L11;
            BuildersKt.launch$default(r3, null, null, new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1(r16, this.$composeImm, null), 3, null);
        L11:
            final CursorAnchorInfoController r10 = new CursorAnchorInfoController(this.$state, this.$layoutState, this.$composeImm, r3);
            PlatformTextInputSession r17 = this.$this_platformSpecificTextInputSession;
            final TransformedTextFieldState r5 = this.$state;
            final ImeOptions r6 = this.$imeOptions;
            final ReceiveContentConfiguration r7 = this.$receiveContentConfiguration;
            final ComposeInputMethodManager r8 = this.$composeImm;
            final Function1<ImeAction, Unit> r9 = this.$onImeAction;
            final TextLayoutState r11 = this.$layoutState;
            final Function0<Unit> r12 = this.$updateSelectionState;
            final ViewConfiguration r13 = this.$viewConfiguration;
            this.label = 1;
            if (r17.startInputMethod(new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$$ExternalSyntheticLambda0(r5, r6, r7, r8, r9, r10, r11, r12, r13), (Continuation) this) != r0) goto L15;
            return r0;
        }

        private static final InputConnection invokeSuspend$lambda$3(final TransformedTextFieldState r11, ImeOptions r12, ReceiveContentConfiguration r13, ComposeInputMethodManager r14, Function1 r15, CursorAnchorInfoController r16, TextLayoutState r17, Function0 r18, ViewConfiguration r19, EditorInfo r20) {
            String[] r10 = null;
            AndroidTextInputSession_androidKt.logDebug$default(null, new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$$ExternalSyntheticLambda1(r11), 1, null);
            AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1 r0 = new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1(new DefaultImeEditCommandScope(r11), r11, r14, r15, r13, r16, r17, r18, r19);
            TextFieldCharSequence r1 = r11.getVisualText();
            long r2 = r11.getVisualText().m1720getSelectiond9O1mEE();
            if (r13 == null) goto L5;
            r10 = AndroidTextInputSession_androidKt.access$getALL_MIME_TYPES$p();
        L5:
            EditorInfo_androidKt.m1777updatepLxbY9I(r20, r1, r2, r12, r10);
            return new StatelessInputConnection(r0, r20);
        }

        private static final String invokeSuspend$lambda$3$lambda$1(TransformedTextFieldState r2) {
            return "createInputConnection(value=\"" + r2.getVisualText() + "\")";
        }
    }

    public static final /* synthetic */ String[] access$getALL_MIME_TYPES$p() {
        return ALL_MIME_TYPES;
    }

    public static /* synthetic */ void getTIA_DEBUG$annotations() {
    }

    private static final void logDebug(String r0, Function0<String> r1) {
    }

    public static final Object platformSpecificTextInputSession(PlatformTextInputSession r13, TransformedTextFieldState r14, TextLayoutState r15, ImeOptions r16, ReceiveContentConfiguration r17, Function1<? super ImeAction, Unit> r18, Function0<Unit> r19, MutableSharedFlow<Unit> r20, ViewConfiguration r21, Continuation<?> r22) {
        if ((r22 instanceof AnonymousClass1) == false) goto L7;
        AnonymousClass1 r1 = (AnonymousClass1) r22;
        if ((r1.label & Integer.MIN_VALUE) == 0) goto L7;
        r1.label -= Integer.MIN_VALUE;
    L8:
        AnonymousClass1 r12 = r1;
        Object r0 = r12.result;
        Object r2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r3 = r12.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L12;
        ResultKt.throwOnFailure(r0);
    L18:
        throw new KotlinNothingValueException();
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r0);
        ComposeInputMethodManager r9 = ComposeInputMethodManager_androidKt.ComposeInputMethodManager(r13.getView());
        r12.label = 1;
        if (platformSpecificTextInputSession(r13, r14, r15, r16, r17, r18, r19, r9, r20, r21, r12) != r2) goto L18;
        return r2;
    L7:
        r1 = new AnonymousClass1(r22);
        goto L8
    }

    public static /* synthetic */ Object platformSpecificTextInputSession$default(PlatformTextInputSession r1, TransformedTextFieldState r2, TextLayoutState r3, ImeOptions r4, ReceiveContentConfiguration r5, Function1 r6, Function0 r7, MutableSharedFlow r8, ViewConfiguration r9, Continuation r10, int r11, Object r12) {
        if ((r11 & 32) == 0) goto L6;
        r7 = null;
    L6:
        if ((r11 & 64) == 0) goto L9;
        r8 = null;
    L9:
        if ((r11 & 128) == 0) goto L12;
        r9 = null;
    L12:
        return platformSpecificTextInputSession(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    public static final Object platformSpecificTextInputSession(PlatformTextInputSession r17, TransformedTextFieldState r18, TextLayoutState r19, ImeOptions r20, ReceiveContentConfiguration r21, Function1<? super ImeAction, Unit> r22, Function0<Unit> r23, ComposeInputMethodManager r24, MutableSharedFlow<Unit> r25, ViewConfiguration r26, Continuation<?> r27) {
        if ((r27 instanceof AnonymousClass2) == false) goto L7;
        AnonymousClass2 r1 = (AnonymousClass2) r27;
        if ((r1.label & Integer.MIN_VALUE) == 0) goto L7;
        r1.label -= Integer.MIN_VALUE;
    L8:
        Object r0 = r1.result;
        Object r2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r3 = r1.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L12;
        ResultKt.throwOnFailure(r0);
    L18:
        throw new KotlinNothingValueException();
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r0);
        AnonymousClass3 r5 = new AnonymousClass3(r25, r18, r19, r24, r17, r20, r21, r22, r23, r26, null);
        r1.label = 1;
        if (CoroutineScopeKt.coroutineScope(r5, r1) != r2) goto L18;
        return r2;
    L7:
        r1 = new AnonymousClass2(r27);
        goto L8
    }

    static {
        ALL_MIME_TYPES = new String[]{"*/*", "image/*", "video/*"};
    }

    static /* synthetic */ void logDebug$default(String r0, Function0 r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r0 = TIA_TAG;
    L5:
        logDebug(r0, r1);
    }
}
