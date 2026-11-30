package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: LongPressTextDragObserver.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0080@¢\u0006\u0002\u0010\u0005\u001a\u001a\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0080@¢\u0006\u0002\u0010\u0005\u001a\u001a\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010\u0005\u001a\u001a\u0010\b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010\u0005¨\u0006\t"}, d2 = {"detectDragGesturesAfterLongPressWithObserver", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "observer", "Landroidx/compose/foundation/text/TextDragObserver;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Landroidx/compose/foundation/text/TextDragObserver;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectDownAndDragGesturesWithObserver", "detectPreDragGesturesWithObserver", "detectDragGesturesWithObserver", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LongPressTextDragObserverKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2, reason: invalid class name */
    /* JADX INFO: compiled from: LongPressTextDragObserver.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
        final /* synthetic */ TextDragObserver $observer;
        final /* synthetic */ PointerInputScope $this_detectDownAndDragGesturesWithObserver;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: LongPressTextDragObserver.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$1", f = "LongPressTextDragObserver.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ TextDragObserver $observer;
            final /* synthetic */ PointerInputScope $this_detectDownAndDragGesturesWithObserver;
            int label;

            AnonymousClass1(PointerInputScope r1, TextDragObserver r2, Continuation<? super AnonymousClass1> r3) {
                this.$this_detectDownAndDragGesturesWithObserver = r1;
                this.$observer = r2;
                super(2, r3);
            }

            public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
                return new AnonymousClass1(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, r3);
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
                if (r1 != 1) goto L7;
                ResultKt.throwOnFailure(r5);
            L12:
                return Unit.INSTANCE;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                ResultKt.throwOnFailure(r5);
                this.label = 1;
                if (LongPressTextDragObserverKt.access$detectPreDragGesturesWithObserver(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, (Continuation) this) != r0) goto L12;
                return r0;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: LongPressTextDragObserver.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$2", f = "LongPressTextDragObserver.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
        static final class C00292 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ TextDragObserver $observer;
            final /* synthetic */ PointerInputScope $this_detectDownAndDragGesturesWithObserver;
            int label;

            C00292(PointerInputScope r1, TextDragObserver r2, Continuation<? super C00292> r3) {
                this.$this_detectDownAndDragGesturesWithObserver = r1;
                this.$observer = r2;
                super(2, r3);
            }

            public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
                return new C00292(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, r3);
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
                if (r1 != 1) goto L7;
                ResultKt.throwOnFailure(r5);
            L12:
                return Unit.INSTANCE;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                ResultKt.throwOnFailure(r5);
                this.label = 1;
                if (LongPressTextDragObserverKt.access$detectDragGesturesWithObserver(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, (Continuation) this) != r0) goto L12;
                return r0;
            }
        }

        AnonymousClass2(PointerInputScope r1, TextDragObserver r2, Continuation<? super AnonymousClass2> r3) {
            this.$this_detectDownAndDragGesturesWithObserver = r1;
            this.$observer = r2;
            super(2, r3);
        }

        public final Continuation<Unit> create(Object r3, Continuation<?> r4) {
            Continuation<Unit> r0 = new AnonymousClass2(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, r4);
            r0.L$0 = r3;
            return r0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((CoroutineScope) r1, (Continuation) r2);
        }

        public final Object invoke(CoroutineScope r1, Continuation<? super Job> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object r8) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) goto L7;
            ResultKt.throwOnFailure(r8);
            CoroutineScope r0 = (CoroutineScope) this.L$0;
            BuildersKt.launch$default(r0, null, CoroutineStart.UNDISPATCHED, new AnonymousClass1(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, null), 1, null);
            return BuildersKt.launch$default(r0, null, CoroutineStart.UNDISPATCHED, new C00292(this.$this_detectDownAndDragGesturesWithObserver, this.$observer, null), 1, null);
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LongPressTextDragObserver.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", i = {0, 1, 1}, l = {87, 91}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down"}, s = {"L$0", "L$0", "L$1"})
    static final class C01882 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextDragObserver $observer;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C01882(TextDragObserver r1, Continuation<? super C01882> r2) {
            this.$observer = r1;
            super(2, r2);
        }

        public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
            Continuation<Unit> r0 = new C01882(this.$observer, r3);
            r0.L$0 = r2;
            return r0;
        }

        public final Object invoke(AwaitPointerEventScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((AwaitPointerEventScope) r1, (Continuation) r2);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0061 -> B:18:0x0064). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object r13) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L8;
            PointerInputChange r2 = (PointerInputChange) this.L$1;
            AwaitPointerEventScope r4 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r13);
        L18:
            List r14 = ((PointerEvent) r13).getChanges();
            int r5 = r14.size();
            int r6 = 0;
        L19:
            if (r6 >= r5) goto L26;
            PointerInputChange r7 = (PointerInputChange) r14.get(r6);
            if (PointerId.equals-impl0(r7.getId-J3iCeTQ(), r2.getId-J3iCeTQ()) == false) goto L25;
            if (r7.getPressed() == false) goto L25;
        L15:
            this.L$0 = r4;
            this.L$1 = r2;
            this.label = 2;
            r13 = AwaitPointerEventScope.awaitPointerEvent$default(r4, null, (Continuation) this, 1, null);
            if (r13 != r0) goto L18;
        L17:
            return r0;
        L25:
            r6 = r6 + 1;
            goto L19
        L26:
            this.$observer.onUp();
            return Unit.INSTANCE;
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            AwaitPointerEventScope r3 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r13);
        L14:
            PointerInputChange r15 = (PointerInputChange) r13;
            this.$observer.mo1604onDownk4lQ0M(r15.getPosition-F1C5BW0());
            r4 = r3;
            r2 = r15;
            goto L15
        L10:
            ResultKt.throwOnFailure(r13);
            AwaitPointerEventScope r8 = (AwaitPointerEventScope) this.L$0;
            this.L$0 = r8;
            this.label = 1;
            r13 = TapGestureDetectorKt.awaitFirstDown$default(r8, false, null, (Continuation) this, 2, null);
            if (r13 == r0) goto L17;
            r3 = r8;
            goto L14
        }
    }

    public static /* synthetic */ Unit $r8$lambda$4JrOpMbPeIfpiM7JafbBPxIu6yU(TextDragObserver r0) {
        return detectDragGesturesWithObserver$lambda$6(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$4yPSlcM81RYYTfjHxsltQwB3dak(TextDragObserver r0, PointerInputChange r1, Offset r2) {
        return detectDragGesturesWithObserver$lambda$7(r0, r1, r2);
    }

    public static /* synthetic */ Unit $r8$lambda$BxUVMtFf8T5L6HwF6QZSBFkKBIw(TextDragObserver r0, Offset r1) {
        return detectDragGesturesAfterLongPressWithObserver$lambda$0(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$I7RA1G80Zyp1Nh06HCr3AyEVk54(TextDragObserver r0, Offset r1) {
        return detectDragGesturesWithObserver$lambda$4(r0, r1);
    }

    public static /* synthetic */ Unit $r8$lambda$IGNlwkPL6wAf2SOUj2o8KxnhFXc(TextDragObserver r0) {
        return detectDragGesturesWithObserver$lambda$5(r0);
    }

    /* JADX INFO: renamed from: $r8$lambda$KG9i-W3k5NRyxwneIAObTbAfFJg, reason: not valid java name */
    public static /* synthetic */ Unit m1551$r8$lambda$KG9iW3k5NRyxwneIAObTbAfFJg(TextDragObserver r0, PointerInputChange r1, Offset r2) {
        return detectDragGesturesAfterLongPressWithObserver$lambda$3(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$a_51KwsAYP-WrlnhX2HrHu7Vc8s, reason: not valid java name */
    public static /* synthetic */ Unit m1552$r8$lambda$a_51KwsAYPWrlnhX2HrHu7Vc8s(TextDragObserver r0) {
        return detectDragGesturesAfterLongPressWithObserver$lambda$1(r0);
    }

    public static /* synthetic */ Unit $r8$lambda$thyAFLDLuSksm_g_yxnnHTSbygo(TextDragObserver r0) {
        return detectDragGesturesAfterLongPressWithObserver$lambda$2(r0);
    }

    public static final /* synthetic */ Object access$detectDragGesturesWithObserver(PointerInputScope r0, TextDragObserver r1, Continuation r2) {
        return detectDragGesturesWithObserver(r0, r1, r2);
    }

    public static final /* synthetic */ Object access$detectPreDragGesturesWithObserver(PointerInputScope r0, TextDragObserver r1, Continuation r2) {
        return detectPreDragGesturesWithObserver(r0, r1, r2);
    }

    public static final Object detectDragGesturesAfterLongPressWithObserver(PointerInputScope r6, final TextDragObserver r7, Continuation<? super Unit> r8) {
        Object r9 = DragGestureDetectorKt.detectDragGesturesAfterLongPress(r6, new LongPressTextDragObserverKt$$ExternalSyntheticLambda4(r7), new LongPressTextDragObserverKt$$ExternalSyntheticLambda5(r7), new LongPressTextDragObserverKt$$ExternalSyntheticLambda6(r7), new LongPressTextDragObserverKt$$ExternalSyntheticLambda7(r7), r8);
        if (r9 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r9;
    L6:
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGesturesAfterLongPressWithObserver$lambda$1(TextDragObserver r0) {
        r0.onStop();
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGesturesAfterLongPressWithObserver$lambda$3(TextDragObserver r0, PointerInputChange r1, Offset r2) {
        r0.mo1605onDragk4lQ0M(r2.unbox-impl());
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGesturesAfterLongPressWithObserver$lambda$0(TextDragObserver r2, Offset r3) {
        r2.mo1606onStartk4lQ0M(r3.unbox-impl());
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGesturesAfterLongPressWithObserver$lambda$2(TextDragObserver r0) {
        r0.onCancel();
        return Unit.INSTANCE;
    }

    public static final Object detectDownAndDragGesturesWithObserver(PointerInputScope r2, TextDragObserver r3, Continuation<? super Unit> r4) {
        Object r5 = CoroutineScopeKt.coroutineScope(new AnonymousClass2(r2, r3, null), r4);
        if (r5 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r5;
    L6:
        return Unit.INSTANCE;
    }

    private static final Object detectPreDragGesturesWithObserver(PointerInputScope r2, TextDragObserver r3, Continuation<? super Unit> r4) {
        Object r5 = ForEachGestureKt.awaitEachGesture(r2, new C01882(r3, null), r4);
        if (r5 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r5;
    L6:
        return Unit.INSTANCE;
    }

    private static final Object detectDragGesturesWithObserver(PointerInputScope r6, final TextDragObserver r7, Continuation<? super Unit> r8) {
        Object r9 = DragGestureDetectorKt.detectDragGestures(r6, new LongPressTextDragObserverKt$$ExternalSyntheticLambda0(r7), new LongPressTextDragObserverKt$$ExternalSyntheticLambda1(r7), new LongPressTextDragObserverKt$$ExternalSyntheticLambda2(r7), new LongPressTextDragObserverKt$$ExternalSyntheticLambda3(r7), r8);
        if (r9 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r9;
    L6:
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGesturesWithObserver$lambda$5(TextDragObserver r0) {
        r0.onStop();
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGesturesWithObserver$lambda$7(TextDragObserver r0, PointerInputChange r1, Offset r2) {
        r0.mo1605onDragk4lQ0M(r2.unbox-impl());
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGesturesWithObserver$lambda$4(TextDragObserver r2, Offset r3) {
        r2.mo1606onStartk4lQ0M(r3.unbox-impl());
        return Unit.INSTANCE;
    }

    private static final Unit detectDragGesturesWithObserver$lambda$6(TextDragObserver r0) {
        r0.onCancel();
        return Unit.INSTANCE;
    }
}
