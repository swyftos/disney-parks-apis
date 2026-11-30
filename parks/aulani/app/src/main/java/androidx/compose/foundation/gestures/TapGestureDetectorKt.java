package androidx.compose.foundation.gestures;

import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import androidx.compose.ui.input.pointer.PointerEvent_androidKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.unit.Density;
import androidx.core.view.InputDeviceCompat;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: TapGestureDetector.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000|\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u008b\u0001\u0010\t\u001a\u00020\u0005*\u00020\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2/\b\u0002\u0010\u000e\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0001¢\u0006\u0002\b\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH\u0086@¢\u0006\u0002\u0010\u0010\u001a\u0012\u0010\u0011\u001a\u00020\u0005*\u00020\u0012H\u0082@¢\u0006\u0002\u0010\u0013\u001a\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015*\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010\u0017\u001a[\u0010\u0018\u001a\u00020\u0005*\u00020\n2/\b\u0002\u0010\u000e\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0001¢\u0006\u0002\b\u00072\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH\u0080@¢\u0006\u0002\u0010\u0019\u001a\u001c\u0010\u001a\u001a\u00020\u0015*\u00020\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0087@¢\u0006\u0002\u0010\u001d\u001a&\u0010\u001a\u001a\u00020\u0015*\u00020\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010 \u001a&\u0010!\u001a\u00020\u0015*\u00020\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0080@¢\u0006\u0002\u0010 \u001a\u001e\u0010\"\u001a\u00020\u001c*\u00020#2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010$\u001a\u00020\u001cH\u0000\u001a\u0014\u0010%\u001a\u0004\u0018\u00010\u0015*\u00020\u0012H\u0087@¢\u0006\u0002\u0010\u0013\u001a\u001e\u0010%\u001a\u0004\u0018\u00010\u0015*\u00020\u00122\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0086@¢\u0006\u0002\u0010&\u001a\u001c\u0010'\u001a\u00020(*\u00020\u00122\b\b\u0002\u0010\u001e\u001a\u00020\u001fH\u0080@¢\u0006\u0002\u0010&\u001aL\u00106\u001a\u000207*\u0002082\u0006\u00109\u001a\u0002072\b\b\u0002\u0010:\u001a\u0002022'\u0010;\u001a#\b\u0001\u0012\u0004\u0012\u000208\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060<¢\u0006\u0002\b\u0007H\u0002¢\u0006\u0002\u0010=\"7\u0010\u0000\u001a)\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0001¢\u0006\u0002\b\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"*\u0010*\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c8F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100\"\u001a\u00101\u001a\u0002028BX\u0082\u0004¢\u0006\f\u0012\u0004\b3\u0010,\u001a\u0004\b4\u00105¨\u0006>"}, d2 = {"NoPressGesture", "Lkotlin/Function3;", "Landroidx/compose/foundation/gestures/PressGestureScope;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function3;", "detectTapGestures", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "onDoubleTap", "Lkotlin/Function1;", "onLongPress", "onPress", "onTap", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consumeUntilUp", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitSecondDown", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "firstUp", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/ui/input/pointer/PointerInputChange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectTapAndPress", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitFirstDown", "requireUnconsumed", "", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;ZLandroidx/compose/ui/input/pointer/PointerEventPass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitPrimaryFirstDown", "isChangedToDown", "Landroidx/compose/ui/input/pointer/PointerEvent;", "onlyPrimaryMouseButton", "waitForUpOrCancellation", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/ui/input/pointer/PointerEventPass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitForLongPress", "Landroidx/compose/foundation/gestures/LongPressResult;", "value", "DetectTapGesturesEnableNewDispatchingBehavior", "getDetectTapGesturesEnableNewDispatchingBehavior$annotations", "()V", "getDetectTapGesturesEnableNewDispatchingBehavior", "()Z", "setDetectTapGesturesEnableNewDispatchingBehavior", "(Z)V", "coroutineStartForCurrentDispatchBehavior", "Lkotlinx/coroutines/CoroutineStart;", "getCoroutineStartForCurrentDispatchBehavior$annotations", "getCoroutineStartForCurrentDispatchBehavior", "()Lkotlinx/coroutines/CoroutineStart;", "launchAwaitingReset", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;", "resetJob", "start", "block", "Lkotlin/Function2;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/Job;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TapGestureDetectorKt {
    private static final Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> NoPressGesture = null;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDown$2, reason: invalid class name */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0, 0, 0}, l = {291}, m = "awaitFirstDown", n = {"$this$awaitFirstDown", "pass", "requireUnconsumed"}, s = {"L$0", "L$1", "Z$0"})
    static final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return TapGestureDetectorKt.awaitFirstDown(null, false, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitPrimaryFirstDown$1, reason: invalid class name */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0, 0, 0}, l = {304}, m = "awaitPrimaryFirstDown", n = {"$this$awaitPrimaryFirstDown", "pass", "requireUnconsumed"}, s = {"L$0", "L$1", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return TapGestureDetectorKt.awaitPrimaryFirstDown(null, false, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2", f = "TapGestureDetector.kt", i = {0, 0}, l = {227}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull", "minUptime"}, s = {"L$0", "J$0"})
    static final class C01312 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super PointerInputChange>, Object> {
        final /* synthetic */ PointerInputChange $firstUp;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;

        C01312(PointerInputChange r1, Continuation<? super C01312> r2) {
            this.$firstUp = r1;
            super(2, r2);
        }

        public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
            Continuation<Unit> r0 = new C01312(this.$firstUp, r3);
            r0.L$0 = r2;
            return r0;
        }

        public final Object invoke(AwaitPointerEventScope r1, Continuation<? super PointerInputChange> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((AwaitPointerEventScope) r1, (Continuation) r2);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0047 -> B:12:0x004a). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object r12) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            long r3 = this.J$0;
            AwaitPointerEventScope r2 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r12);
            AwaitPointerEventScope r5 = r2;
        L12:
            PointerInputChange r13 = (PointerInputChange) r12;
            if (r13.getUptimeMillis() >= r3) goto L14;
        L9:
            this.L$0 = r5;
            this.J$0 = r3;
            this.label = 1;
            r12 = TapGestureDetectorKt.awaitFirstDown$default(r5, false, null, (Continuation) this, 3, null);
            if (r12 != r0) goto L12;
            return r0;
        L14:
            return r13;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.throwOnFailure(r12);
            AwaitPointerEventScope r14 = (AwaitPointerEventScope) this.L$0;
            r3 = this.$firstUp.getUptimeMillis() + r14.getViewConfiguration().getDoubleTapMinTimeMillis();
            r5 = r14;
            goto L9
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0}, l = {209}, m = "consumeUntilUp", n = {"$this$consumeUntilUp"}, s = {"L$0"})
    static final class C01321 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01321(Continuation<? super C01321> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return TapGestureDetectorKt.access$consumeUntilUp(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2", f = "TapGestureDetector.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
    static final class C01332 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> $onPress;
        final /* synthetic */ Function1<Offset, Unit> $onTap;
        final /* synthetic */ PressGestureScopeImpl $pressScope;
        final /* synthetic */ PointerInputScope $this_detectTapAndPress;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: TapGestureDetector.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1", f = "TapGestureDetector.kt", i = {0, 0, 1}, l = {251, InputDeviceCompat.SOURCE_KEYBOARD}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "resetJob", "resetJob"}, s = {"L$0", "L$1", "L$0"})
        static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CoroutineScope $$this$coroutineScope;
            final /* synthetic */ Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> $onPress;
            final /* synthetic */ Function1<Offset, Unit> $onTap;
            final /* synthetic */ PressGestureScopeImpl $pressScope;
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$1", f = "TapGestureDetector.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {})
            static final class C00161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PointerInputChange $down;
                final /* synthetic */ Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> $onPress;
                final /* synthetic */ PressGestureScopeImpl $pressScope;
                int label;

                /* JADX WARN: Multi-variable type inference failed */
                C00161(Function3<? super PressGestureScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> r1, PressGestureScopeImpl r2, PointerInputChange r3, Continuation<? super C00161> r4) {
                    this.$onPress = r1;
                    this.$pressScope = r2;
                    this.$down = r3;
                    super(2, r4);
                }

                public final Continuation<Unit> create(Object r3, Continuation<?> r4) {
                    return new C00161(this.$onPress, this.$pressScope, this.$down, r4);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                    return invoke((CoroutineScope) r1, (Continuation) r2);
                }

                public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
                    return create(r1, r2).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object r6) {
                    Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int r1 = this.label;
                    if (r1 == 0) goto L8;
                    if (r1 != 1) goto L7;
                    ResultKt.throwOnFailure(r6);
                L12:
                    return Unit.INSTANCE;
                L7:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                L8:
                    ResultKt.throwOnFailure(r6);
                    Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> r7 = this.$onPress;
                    PressGestureScopeImpl r2 = this.$pressScope;
                    Offset r3 = Offset.box-impl(this.$down.getPosition-F1C5BW0());
                    this.label = 1;
                    if (r7.invoke(r2, r3, this) != r0) goto L12;
                    return r0;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$2", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00172 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PressGestureScopeImpl $pressScope;
                int label;

                C00172(PressGestureScopeImpl r1, Continuation<? super C00172> r2) {
                    this.$pressScope = r1;
                    super(2, r2);
                }

                public final Continuation<Unit> create(Object r1, Continuation<?> r2) {
                    return new C00172(this.$pressScope, r2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                    return invoke((CoroutineScope) r1, (Continuation) r2);
                }

                public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
                    return create(r1, r2).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object r2) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) goto L7;
                    ResultKt.throwOnFailure(r2);
                    this.$pressScope.cancel();
                    return Unit.INSTANCE;
                L7:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1$3", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PressGestureScopeImpl $pressScope;
                int label;

                AnonymousClass3(PressGestureScopeImpl r1, Continuation<? super AnonymousClass3> r2) {
                    this.$pressScope = r1;
                    super(2, r2);
                }

                public final Continuation<Unit> create(Object r1, Continuation<?> r2) {
                    return new AnonymousClass3(this.$pressScope, r2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                    return invoke((CoroutineScope) r1, (Continuation) r2);
                }

                public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
                    return create(r1, r2).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object r2) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) goto L7;
                    ResultKt.throwOnFailure(r2);
                    this.$pressScope.release();
                    return Unit.INSTANCE;
                L7:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(CoroutineScope r1, Function3<? super PressGestureScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> r2, Function1<? super Offset, Unit> r3, PressGestureScopeImpl r4, Continuation<? super AnonymousClass1> r5) {
                this.$$this$coroutineScope = r1;
                this.$onPress = r2;
                this.$onTap = r3;
                this.$pressScope = r4;
                super(2, r5);
            }

            public final Continuation<Unit> create(Object r7, Continuation<?> r8) {
                Continuation<Unit> r0 = new AnonymousClass1(this.$$this$coroutineScope, this.$onPress, this.$onTap, this.$pressScope, r8);
                r0.L$0 = r7;
                return r0;
            }

            public final Object invoke(AwaitPointerEventScope r1, Continuation<? super Unit> r2) {
                return create(r1, r2).invokeSuspend(Unit.INSTANCE);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                return invoke((AwaitPointerEventScope) r1, (Continuation) r2);
            }

            public final Object invokeSuspend(Object r13) {
                Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int r1 = this.label;
                if (r1 == 0) goto L10;
                if (r1 == 1) goto L9;
                if (r1 != 2) goto L8;
                Job r2 = (Job) this.L$0;
                ResultKt.throwOnFailure(r13);
                Job r6 = r2;
            L19:
                PointerInputChange r14 = (PointerInputChange) r13;
                if (r14 != null) goto L22;
                TapGestureDetectorKt.launchAwaitingReset$default(this.$$this$coroutineScope, r6, null, new C00172(this.$pressScope, null), 2, null);
            L26:
                return Unit.INSTANCE;
            L22:
                r14.consume();
                TapGestureDetectorKt.launchAwaitingReset$default(this.$$this$coroutineScope, r6, null, new AnonymousClass3(this.$pressScope, null), 2, null);
                Function1<Offset, Unit> r12 = this.$onTap;
                if (r12 == null) goto L26;
                r12.invoke(Offset.box-impl(r14.getPosition-F1C5BW0()));
                goto L26
            L8:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L9:
                Job r3 = (Job) this.L$1;
                AwaitPointerEventScope r5 = (AwaitPointerEventScope) this.L$0;
                ResultKt.throwOnFailure(r13);
            L13:
                r6 = r3;
                AwaitPointerEventScope r4 = r5;
                PointerInputChange r15 = (PointerInputChange) r13;
                r15.consume();
                if (this.$onPress == TapGestureDetectorKt.access$getNoPressGesture$p()) goto L16;
                TapGestureDetectorKt.launchAwaitingReset$default(this.$$this$coroutineScope, r6, null, new C00161(this.$onPress, this.$pressScope, r15, null), 2, null);
            L16:
                this.L$0 = r6;
                this.L$1 = null;
                this.label = 2;
                r13 = TapGestureDetectorKt.waitForUpOrCancellation$default(r4, null, (Continuation) this, 1, null);
                if (r13 != r0) goto L19;
            L18:
                return r0;
            L10:
                ResultKt.throwOnFailure(r13);
                r5 = (AwaitPointerEventScope) this.L$0;
                r3 = BuildersKt.launch$default(this.$$this$coroutineScope, null, TapGestureDetectorKt.access$getCoroutineStartForCurrentDispatchBehavior(), new TapGestureDetectorKt$detectTapAndPress$2$1$resetJob$1(this.$pressScope, null), 1, null);
                this.L$0 = r5;
                this.L$1 = r3;
                this.label = 1;
                r13 = TapGestureDetectorKt.awaitFirstDown$default(r5, false, null, (Continuation) this, 3, null);
                if (r13 != r0) goto L13;
                goto L13
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        C01332(PointerInputScope r1, Function3<? super PressGestureScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> r2, Function1<? super Offset, Unit> r3, PressGestureScopeImpl r4, Continuation<? super C01332> r5) {
            this.$this_detectTapAndPress = r1;
            this.$onPress = r2;
            this.$onTap = r3;
            this.$pressScope = r4;
            super(2, r5);
        }

        public final Continuation<Unit> create(Object r7, Continuation<?> r8) {
            Continuation<Unit> r0 = new C01332(this.$this_detectTapAndPress, this.$onPress, this.$onTap, this.$pressScope, r8);
            r0.L$0 = r7;
            return r0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((CoroutineScope) r1, (Continuation) r2);
        }

        public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object r10) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            ResultKt.throwOnFailure(r10);
        L12:
            return Unit.INSTANCE;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.throwOnFailure(r10);
            CoroutineScope r4 = (CoroutineScope) this.L$0;
            this.label = 1;
            if (ForEachGestureKt.awaitEachGesture(this.$this_detectTapAndPress, new AnonymousClass1(r4, this.$onPress, this.$onTap, this.$pressScope, null), (Continuation) this) != r0) goto L12;
            return r0;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2", f = "TapGestureDetector.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
    static final class C01342 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Offset, Unit> $onDoubleTap;
        final /* synthetic */ Function1<Offset, Unit> $onLongPress;
        final /* synthetic */ Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> $onPress;
        final /* synthetic */ Function1<Offset, Unit> $onTap;
        final /* synthetic */ PointerInputScope $this_detectTapGestures;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: TapGestureDetector.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1", f = "TapGestureDetector.kt", i = {0, 1, 1, 2, 2, 2, 3, 4, 4, 4, 5, 5, 6, 6, 6, 6, 7}, l = {105, 116, 119, 122, 149, 167, 169, 180}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "resetJob", "$this$awaitEachGesture", "down", "resetJob", "resetJob", "$this$awaitEachGesture", "upOrCancel", "cancelOrReleaseJob", "resetJob", "upOrCancel", "$this$awaitEachGesture", "resetJob", "upOrCancel", "secondDown", "resetJob"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0"})
        static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CoroutineScope $$this$coroutineScope;
            final /* synthetic */ Function1<Offset, Unit> $onDoubleTap;
            final /* synthetic */ Function1<Offset, Unit> $onLongPress;
            final /* synthetic */ Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> $onPress;
            final /* synthetic */ Function1<Offset, Unit> $onTap;
            final /* synthetic */ PressGestureScopeImpl $pressScope;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$1", f = "TapGestureDetector.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
            static final class C00181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PointerInputChange $down;
                final /* synthetic */ Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> $onPress;
                final /* synthetic */ PressGestureScopeImpl $pressScope;
                int label;

                /* JADX WARN: Multi-variable type inference failed */
                C00181(Function3<? super PressGestureScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> r1, PressGestureScopeImpl r2, PointerInputChange r3, Continuation<? super C00181> r4) {
                    this.$onPress = r1;
                    this.$pressScope = r2;
                    this.$down = r3;
                    super(2, r4);
                }

                public final Continuation<Unit> create(Object r3, Continuation<?> r4) {
                    return new C00181(this.$onPress, this.$pressScope, this.$down, r4);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                    return invoke((CoroutineScope) r1, (Continuation) r2);
                }

                public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
                    return create(r1, r2).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object r6) {
                    Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int r1 = this.label;
                    if (r1 == 0) goto L8;
                    if (r1 != 1) goto L7;
                    ResultKt.throwOnFailure(r6);
                L12:
                    return Unit.INSTANCE;
                L7:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                L8:
                    ResultKt.throwOnFailure(r6);
                    Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> r7 = this.$onPress;
                    PressGestureScopeImpl r2 = this.$pressScope;
                    Offset r3 = Offset.box-impl(this.$down.getPosition-F1C5BW0());
                    this.label = 1;
                    if (r7.invoke(r2, r3, this) != r0) goto L12;
                    return r0;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$2", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C00192 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PressGestureScopeImpl $pressScope;
                int label;

                C00192(PressGestureScopeImpl r1, Continuation<? super C00192> r2) {
                    this.$pressScope = r1;
                    super(2, r2);
                }

                public final Continuation<Unit> create(Object r1, Continuation<?> r2) {
                    return new C00192(this.$pressScope, r2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                    return invoke((CoroutineScope) r1, (Continuation) r2);
                }

                public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
                    return create(r1, r2).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object r2) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) goto L7;
                    ResultKt.throwOnFailure(r2);
                    this.$pressScope.release();
                    return Unit.INSTANCE;
                L7:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$3", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PressGestureScopeImpl $pressScope;
                int label;

                AnonymousClass3(PressGestureScopeImpl r1, Continuation<? super AnonymousClass3> r2) {
                    this.$pressScope = r1;
                    super(2, r2);
                }

                public final Continuation<Unit> create(Object r1, Continuation<?> r2) {
                    return new AnonymousClass3(this.$pressScope, r2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                    return invoke((CoroutineScope) r1, (Continuation) r2);
                }

                public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
                    return create(r1, r2).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object r2) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) goto L7;
                    ResultKt.throwOnFailure(r2);
                    this.$pressScope.cancel();
                    return Unit.INSTANCE;
                L7:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$4", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PressGestureScopeImpl $pressScope;
                int label;

                AnonymousClass4(PressGestureScopeImpl r1, Continuation<? super AnonymousClass4> r2) {
                    this.$pressScope = r1;
                    super(2, r2);
                }

                public final Continuation<Unit> create(Object r1, Continuation<?> r2) {
                    return new AnonymousClass4(this.$pressScope, r2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                    return invoke((CoroutineScope) r1, (Continuation) r2);
                }

                public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
                    return create(r1, r2).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object r2) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) goto L7;
                    ResultKt.throwOnFailure(r2);
                    this.$pressScope.release();
                    return Unit.INSTANCE;
                L7:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$5", f = "TapGestureDetector.kt", i = {}, l = {157, 158}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Job $cancelOrReleaseJob;
                final /* synthetic */ PressGestureScopeImpl $pressScope;
                int label;

                AnonymousClass5(Job r1, PressGestureScopeImpl r2, Continuation<? super AnonymousClass5> r3) {
                    this.$cancelOrReleaseJob = r1;
                    this.$pressScope = r2;
                    super(2, r3);
                }

                public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
                    return new AnonymousClass5(this.$cancelOrReleaseJob, this.$pressScope, r3);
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
                    if (r1 == 0) goto L10;
                    if (r1 == 1) goto L9;
                    if (r1 != 2) goto L8;
                    ResultKt.throwOnFailure(r5);
                L17:
                    return Unit.INSTANCE;
                L8:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                L9:
                    ResultKt.throwOnFailure(r5);
                L13:
                    this.label = 2;
                    if (this.$pressScope.reset((Continuation) this) != r0) goto L17;
                L15:
                    return r0;
                L10:
                    ResultKt.throwOnFailure(r5);
                    this.label = 1;
                    if (this.$cancelOrReleaseJob.join((Continuation) this) != r0) goto L13;
                    goto L13
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$6", f = "TapGestureDetector.kt", i = {}, l = {161}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> $onPress;
                final /* synthetic */ PressGestureScopeImpl $pressScope;
                final /* synthetic */ PointerInputChange $secondDown;
                int label;

                /* JADX WARN: Multi-variable type inference failed */
                AnonymousClass6(Function3<? super PressGestureScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> r1, PressGestureScopeImpl r2, PointerInputChange r3, Continuation<? super AnonymousClass6> r4) {
                    this.$onPress = r1;
                    this.$pressScope = r2;
                    this.$secondDown = r3;
                    super(2, r4);
                }

                public final Continuation<Unit> create(Object r3, Continuation<?> r4) {
                    return new AnonymousClass6(this.$onPress, this.$pressScope, this.$secondDown, r4);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                    return invoke((CoroutineScope) r1, (Continuation) r2);
                }

                public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
                    return create(r1, r2).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object r6) {
                    Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int r1 = this.label;
                    if (r1 == 0) goto L8;
                    if (r1 != 1) goto L7;
                    ResultKt.throwOnFailure(r6);
                L12:
                    return Unit.INSTANCE;
                L7:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                L8:
                    ResultKt.throwOnFailure(r6);
                    Function3<PressGestureScope, Offset, Continuation<? super Unit>, Object> r7 = this.$onPress;
                    PressGestureScopeImpl r2 = this.$pressScope;
                    Offset r3 = Offset.box-impl(this.$secondDown.getPosition-F1C5BW0());
                    this.label = 1;
                    if (r7.invoke(r2, r3, this) != r0) goto L12;
                    return r0;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$7", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PressGestureScopeImpl $pressScope;
                int label;

                AnonymousClass7(PressGestureScopeImpl r1, Continuation<? super AnonymousClass7> r2) {
                    this.$pressScope = r1;
                    super(2, r2);
                }

                public final Continuation<Unit> create(Object r1, Continuation<?> r2) {
                    return new AnonymousClass7(this.$pressScope, r2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                    return invoke((CoroutineScope) r1, (Continuation) r2);
                }

                public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
                    return create(r1, r2).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object r2) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) goto L7;
                    ResultKt.throwOnFailure(r2);
                    this.$pressScope.release();
                    return Unit.INSTANCE;
                L7:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8, reason: invalid class name */
            /* JADX INFO: compiled from: TapGestureDetector.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1$8", f = "TapGestureDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ PressGestureScopeImpl $pressScope;
                int label;

                AnonymousClass8(PressGestureScopeImpl r1, Continuation<? super AnonymousClass8> r2) {
                    this.$pressScope = r1;
                    super(2, r2);
                }

                public final Continuation<Unit> create(Object r1, Continuation<?> r2) {
                    return new AnonymousClass8(this.$pressScope, r2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                    return invoke((CoroutineScope) r1, (Continuation) r2);
                }

                public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
                    return create(r1, r2).invokeSuspend(Unit.INSTANCE);
                }

                public final Object invokeSuspend(Object r2) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) goto L7;
                    ResultKt.throwOnFailure(r2);
                    this.$pressScope.cancel();
                    return Unit.INSTANCE;
                L7:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(CoroutineScope r1, Function3<? super PressGestureScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> r2, Function1<? super Offset, Unit> r3, Function1<? super Offset, Unit> r4, Function1<? super Offset, Unit> r5, PressGestureScopeImpl r6, Continuation<? super AnonymousClass1> r7) {
                this.$$this$coroutineScope = r1;
                this.$onPress = r2;
                this.$onLongPress = r3;
                this.$onDoubleTap = r4;
                this.$onTap = r5;
                this.$pressScope = r6;
                super(2, r7);
            }

            public final Continuation<Unit> create(Object r9, Continuation<?> r10) {
                Continuation<Unit> r0 = new AnonymousClass1(this.$$this$coroutineScope, this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, this.$pressScope, r10);
                r0.L$0 = r9;
                return r0;
            }

            public final Object invoke(AwaitPointerEventScope r1, Continuation<? super Unit> r2) {
                return create(r1, r2).invokeSuspend(Unit.INSTANCE);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
                return invoke((AwaitPointerEventScope) r1, (Continuation) r2);
            }

            public final Object invokeSuspend(Object r22) {
                Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: goto L14;
                    case 1: goto L13;
                    case 2: goto L12;
                    case 3: goto L11;
                    case 4: goto L10;
                    case 5: goto L9;
                    case 6: goto L8;
                    case 7: goto L7;
                    case 8: goto L6;
                    default: goto L5;
                };
            L6:
                Job r2 = (Job) this.L$0;
                ResultKt.throwOnFailure(r22);
                Job r6 = r2;
            L86:
                TapGestureDetectorKt.launchAwaitingReset$default(this.$$this$coroutineScope, r6, null, new TapGestureDetectorKt$detectTapGestures$2$1$secondUp$1(this.$pressScope, null), 2, null);
                return Unit.INSTANCE;
            L7:
                PointerInputChange r3 = (PointerInputChange) this.L$3;
                PointerInputChange r4 = (PointerInputChange) this.L$2;
                Job r5 = (Job) this.L$1;
                AwaitPointerEventScope r7 = (AwaitPointerEventScope) this.L$0;
                ResultKt.throwOnFailure(r22);
                PointerInputChange r8 = r3;
                Job r15 = r5;
                Object r9 = r22;
            L80:
                LongPressResult r10 = (LongPressResult) r9;
                if (Intrinsics.areEqual(r10, LongPressResult.Success.INSTANCE) == false) goto L89;
                this.$onLongPress.invoke(Offset.box-impl(r8.getPosition-F1C5BW0()));
                this.L$0 = r15;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 8;
                if (TapGestureDetectorKt.access$consumeUntilUp(r7, (Continuation) this) != r1) goto L85;
            L84:
                return r1;
            L85:
                r6 = r15;
                goto L86
            L89:
                if ((r10 instanceof LongPressResult.Released) == false) goto L92;
                PointerInputChange r11 = ((LongPressResult.Released) r10).getFinalUpChange();
                PointerInputChange r12 = r4;
            L75:
                Job r13 = r15;
                if (r11 == null) goto L96;
                r11.consume();
                TapGestureDetectorKt.launchAwaitingReset$default(this.$$this$coroutineScope, r13, null, new AnonymousClass7(this.$pressScope, null), 2, null);
                this.$onDoubleTap.invoke(Offset.box-impl(r11.getPosition-F1C5BW0()));
            L102:
                return Unit.INSTANCE;
            L96:
                TapGestureDetectorKt.launchAwaitingReset$default(this.$$this$coroutineScope, r13, null, new AnonymousClass8(this.$pressScope, null), 2, null);
                Function1<Offset, Unit> r0 = this.$onTap;
                if (r0 == null) goto L102;
                r0.invoke(Offset.box-impl(r12.getPosition-F1C5BW0()));
                goto L102
            L92:
                if ((r10 instanceof LongPressResult.Canceled) == false) goto L100;
                r12 = r4;
                r11 = null;
                goto L75
            L100:
                throw new NoWhenBranchMatchedException();
            L8:
                r12 = (PointerInputChange) this.L$1;
                Job r14 = (Job) this.L$0;
                ResultKt.throwOnFailure(r22);
                r15 = r14;
                Object r16 = r22;
            L74:
                r11 = (PointerInputChange) r16;
                goto L75
            L9:
                Job r17 = (Job) this.L$2;
                PointerInputChange r18 = (PointerInputChange) this.L$1;
                r7 = (AwaitPointerEventScope) this.L$0;
                ResultKt.throwOnFailure(r22);
                Object r19 = r22;
            L60:
                r8 = (PointerInputChange) r19;
                if (r8 != null) goto L65;
                Function1<Offset, Unit> r20 = this.$onTap;
                if (r20 == null) goto L102;
                r20.invoke(Offset.box-impl(r18.getPosition-F1C5BW0()));
                goto L102
            L65:
                r15 = BuildersKt.launch$default(this.$$this$coroutineScope, null, TapGestureDetectorKt.access$getCoroutineStartForCurrentDispatchBehavior(), new AnonymousClass5(r17, this.$pressScope, null), 1, null);
                if (this.$onPress == TapGestureDetectorKt.access$getNoPressGesture$p()) goto L69;
                TapGestureDetectorKt.launchAwaitingReset$default(this.$$this$coroutineScope, r15, null, new AnonymousClass6(this.$onPress, this.$pressScope, r8, null), 2, null);
            L69:
                if (this.$onLongPress != null) goto L76;
                this.L$0 = r15;
                this.L$1 = r18;
                this.L$2 = null;
                this.label = 6;
                r16 = TapGestureDetectorKt.waitForUpOrCancellation$default(r7, null, (Continuation) this, 1, null);
                if (r16 == r1) goto L84;
                r12 = r18;
                goto L74
            L76:
                this.L$0 = r7;
                this.L$1 = r15;
                this.L$2 = r18;
                this.L$3 = r8;
                this.label = 7;
                r9 = TapGestureDetectorKt.waitForLongPress$default(r7, null, (Continuation) this, 1, null);
                if (r9 == r1) goto L84;
                r4 = r18;
                goto L80
            L10:
                Job r21 = (Job) this.L$0;
                ResultKt.throwOnFailure(r22);
                Job r23 = r21;
            L38:
                TapGestureDetectorKt.launchAwaitingReset$default(this.$$this$coroutineScope, r23, null, new C00192(this.$pressScope, null), 2, null);
                return Unit.INSTANCE;
            L11:
                Job r24 = (Job) this.L$2;
                PointerInputChange r25 = (PointerInputChange) this.L$1;
                AwaitPointerEventScope r26 = (AwaitPointerEventScope) this.L$0;
                ResultKt.throwOnFailure(r22);
                Job r110 = r24;
                Object r27 = r22;
            L32:
                LongPressResult r28 = (LongPressResult) r27;
                if (Intrinsics.areEqual(r28, LongPressResult.Success.INSTANCE) == false) goto L41;
                this.$onLongPress.invoke(Offset.box-impl(r25.getPosition-F1C5BW0()));
                this.L$0 = r110;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 4;
                if (TapGestureDetectorKt.access$consumeUntilUp(r26, (Continuation) this) == r1) goto L84;
                r23 = r110;
                goto L38
            L41:
                if ((r28 instanceof LongPressResult.Released) == false) goto L44;
                PointerInputChange r29 = ((LongPressResult.Released) r28).getFinalUpChange();
            L46:
                AwaitPointerEventScope r30 = r26;
            L28:
                Job r31 = r110;
                if (r29 != null) goto L49;
                Job r32 = TapGestureDetectorKt.launchAwaitingReset$default(this.$$this$coroutineScope, r31, null, new AnonymousClass3(this.$pressScope, null), 2, null);
            L50:
                if (r29 == null) goto L102;
                if (this.$onDoubleTap != null) goto L56;
                Function1<Offset, Unit> r33 = this.$onTap;
                if (r33 == null) goto L102;
                r33.invoke(Offset.box-impl(r29.getPosition-F1C5BW0()));
                goto L102
            L56:
                this.L$0 = r30;
                this.L$1 = r29;
                this.L$2 = r32;
                this.label = 5;
                r19 = TapGestureDetectorKt.access$awaitSecondDown(r30, r29, (Continuation) this);
                if (r19 == r1) goto L84;
                AwaitPointerEventScope r210 = r30;
                r18 = r29;
                r17 = r32;
                r7 = r210;
                goto L60
            L49:
                r29.consume();
                r32 = TapGestureDetectorKt.launchAwaitingReset$default(this.$$this$coroutineScope, r31, null, new AnonymousClass4(this.$pressScope, null), 2, null);
                goto L50
            L44:
                if ((r28 instanceof LongPressResult.Canceled) == false) goto L104;
                r29 = null;
                goto L46
            L104:
                throw new NoWhenBranchMatchedException();
            L12:
                Job r34 = (Job) this.L$1;
                r30 = (AwaitPointerEventScope) this.L$0;
                ResultKt.throwOnFailure(r22);
                r110 = r34;
                Object r35 = r22;
            L27:
                r29 = (PointerInputChange) r35;
                goto L28
            L13:
                AwaitPointerEventScope r36 = (AwaitPointerEventScope) this.L$0;
                ResultKt.throwOnFailure(r22);
                r26 = r36;
                Object r37 = r22;
            L18:
                r25 = (PointerInputChange) r37;
                r25.consume();
                r110 = BuildersKt.launch$default(this.$$this$coroutineScope, null, TapGestureDetectorKt.access$getCoroutineStartForCurrentDispatchBehavior(), new TapGestureDetectorKt$detectTapGestures$2$1$resetJob$1(this.$pressScope, null), 1, null);
                if (this.$onPress == TapGestureDetectorKt.access$getNoPressGesture$p()) goto L22;
                TapGestureDetectorKt.launchAwaitingReset$default(this.$$this$coroutineScope, r110, null, new C00181(this.$onPress, this.$pressScope, r25, null), 2, null);
            L22:
                if (this.$onLongPress != null) goto L29;
                this.L$0 = r26;
                this.L$1 = r110;
                this.label = 2;
                r35 = TapGestureDetectorKt.waitForUpOrCancellation$default(r26, null, (Continuation) this, 1, null);
                if (r35 == r1) goto L84;
                r30 = r26;
                goto L27
            L29:
                this.L$0 = r26;
                this.L$1 = r25;
                this.L$2 = r110;
                this.label = 3;
                r27 = TapGestureDetectorKt.waitForLongPress$default(r26, null, (Continuation) this, 1, null);
                if (r27 != r1) goto L32;
            L14:
                ResultKt.throwOnFailure(r22);
                AwaitPointerEventScope r38 = (AwaitPointerEventScope) this.L$0;
                this.L$0 = r38;
                this.label = 1;
                r37 = TapGestureDetectorKt.awaitFirstDown$default(r38, false, null, (Continuation) this, 3, null);
                if (r37 == r1) goto L84;
                r26 = r38;
                goto L18
            L5:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        C01342(PointerInputScope r1, Function3<? super PressGestureScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> r2, Function1<? super Offset, Unit> r3, Function1<? super Offset, Unit> r4, Function1<? super Offset, Unit> r5, Continuation<? super C01342> r6) {
            this.$this_detectTapGestures = r1;
            this.$onPress = r2;
            this.$onLongPress = r3;
            this.$onDoubleTap = r4;
            this.$onTap = r5;
            super(2, r6);
        }

        public final Continuation<Unit> create(Object r8, Continuation<?> r9) {
            Continuation<Unit> r0 = new C01342(this.$this_detectTapGestures, this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, r9);
            r0.L$0 = r8;
            return r0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((CoroutineScope) r1, (Continuation) r2);
        }

        public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object r12) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            ResultKt.throwOnFailure(r12);
        L12:
            return Unit.INSTANCE;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            ResultKt.throwOnFailure(r12);
            CoroutineScope r4 = (CoroutineScope) this.L$0;
            PressGestureScopeImpl r9 = new PressGestureScopeImpl(this.$this_detectTapGestures);
            this.label = 1;
            if (ForEachGestureKt.awaitEachGesture(this.$this_detectTapGestures, new AnonymousClass1(r4, this.$onPress, this.$onLongPress, this.$onDoubleTap, this.$onTap, r9, null), (Continuation) this) != r0) goto L12;
            return r0;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$launchAwaitingReset$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$launchAwaitingReset$1", f = "TapGestureDetector.kt", i = {0}, l = {498, 500}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class C01351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ Job $resetJob;
        private /* synthetic */ Object L$0;
        int label;

        C01351(Job r1, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> r2, Continuation<? super C01351> r3) {
            this.$resetJob = r1;
            this.$block = r2;
            super(2, r3);
        }

        public final Continuation<Unit> create(Object r3, Continuation<?> r4) {
            Continuation<Unit> r0 = new C01351(this.$resetJob, this.$block, r4);
            r0.L$0 = r3;
            return r0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((CoroutineScope) r1, (Continuation) r2);
        }

        public final Object invoke(CoroutineScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object r6) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L8;
            ResultKt.throwOnFailure(r6);
        L19:
            return Unit.INSTANCE;
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            CoroutineScope r2 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(r6);
        L15:
            Function2<CoroutineScope, Continuation<? super Unit>, Object> r7 = this.$block;
            this.L$0 = null;
            this.label = 2;
            if (r7.invoke(r2, this) != r0) goto L19;
        L17:
            return r0;
        L10:
            ResultKt.throwOnFailure(r6);
            r2 = (CoroutineScope) this.L$0;
            if (ComposeFoundationFlags.isDetectTapGesturesImmediateCoroutineDispatchEnabled == false) goto L15;
            this.L$0 = r2;
            this.label = 1;
            if (this.$resetJob.join((Continuation) this) != r0) goto L15;
            goto L15
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForLongPress$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0}, l = {384}, m = "waitForLongPress", n = {"result"}, s = {"L$0"})
    static final class C01361 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01361(Continuation<? super C01361> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return TapGestureDetectorKt.waitForLongPress(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForLongPress$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForLongPress$2", f = "TapGestureDetector.kt", i = {0, 1}, l = {386, 409}, m = "invokeSuspend", n = {"$this$withTimeout", "$this$withTimeout"}, s = {"L$0", "L$0"})
    static final class C01372 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PointerEventPass $pass;
        final /* synthetic */ Ref.ObjectRef<LongPressResult> $result;
        private /* synthetic */ Object L$0;
        int label;

        C01372(PointerEventPass r1, Ref.ObjectRef<LongPressResult> r2, Continuation<? super C01372> r3) {
            this.$pass = r1;
            this.$result = r2;
            super(2, r3);
        }

        public final Continuation<Unit> create(Object r3, Continuation<?> r4) {
            Continuation<Unit> r0 = new C01372(this.$pass, this.$result, r4);
            r0.L$0 = r3;
            return r0;
        }

        public final Object invoke(AwaitPointerEventScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((AwaitPointerEventScope) r1, (Continuation) r2);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00ae -> B:34:0x00b1). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object r14) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L9;
            if (r1 != 2) goto L8;
            AwaitPointerEventScope r2 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r14);
        L34:
            List r15 = ((PointerEvent) r14).getChanges();
            int r5 = r15.size();
            int r6 = 0;
        L35:
            if (r6 >= r5) goto L40;
            if (((PointerInputChange) r15.get(r6)).isConsumed() == true) goto L38;
            r6 = r6 + 1;
            goto L35
        L38:
            this.$result.element = LongPressResult.Canceled.INSTANCE;
        L44:
            return Unit.INSTANCE;
        L40:
            AwaitPointerEventScope r16 = r2;
        L11:
            this.L$0 = r16;
            this.label = 1;
            Object r3 = r16.awaitPointerEvent(this.$pass, (Continuation) this);
            if (r3 == r0) goto L33;
            r2 = r16;
            r14 = r3;
        L15:
            PointerEvent r17 = (PointerEvent) r14;
            List r7 = r17.getChanges();
            int r8 = r7.size();
            int r9 = 0;
        L16:
            if (r9 >= r8) goto L42;
            if (PointerEventKt.changedToUp((PointerInputChange) r7.get(r9)) == false) goto L20;
            r9 = r9 + 1;
            goto L16
        L20:
            if (TapGestureDetector_androidKt.isDeepPress(r17) == false) goto L22;
            this.$result.element = LongPressResult.Success.INSTANCE;
            goto L44
        L22:
            List r18 = r17.getChanges();
            int r10 = r18.size();
            int r11 = 0;
        L23:
            if (r11 >= r10) goto L31;
            PointerInputChange r12 = (PointerInputChange) r18.get(r11);
            if (r12.isConsumed() == true) goto L30;
            if (PointerEventKt.isOutOfBounds-jwHxaWs(r12, r2.getSize-YbymL2g(), r2.getExtendedTouchPadding-NH-jbRc()) == true) goto L30;
            r11 = r11 + 1;
        L30:
            this.$result.element = LongPressResult.Canceled.INSTANCE;
            goto L44
        L31:
            this.L$0 = r2;
            this.label = 2;
            r14 = r2.awaitPointerEvent(PointerEventPass.Final, (Continuation) this);
            if (r14 != r0) goto L34;
        L42:
            this.$result.element = new LongPressResult.Released((PointerInputChange) r17.getChanges().get(0));
        L33:
            return r0;
        L8:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L9:
            r2 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r14);
            goto L15
        L10:
            ResultKt.throwOnFailure(r14);
            r16 = (AwaitPointerEventScope) this.L$0;
            goto L11
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", i = {0, 0, 1, 1}, l = {352, 366}, m = "waitForUpOrCancellation", n = {"$this$waitForUpOrCancellation", "pass", "$this$waitForUpOrCancellation", "pass"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C01382 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01382(Continuation<? super C01382> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return TapGestureDetectorKt.waitForUpOrCancellation(null, null, (Continuation) this);
        }
    }

    public static final /* synthetic */ Object access$awaitSecondDown(AwaitPointerEventScope r0, PointerInputChange r1, Continuation r2) {
        return awaitSecondDown(r0, r1, r2);
    }

    public static final /* synthetic */ Object access$consumeUntilUp(AwaitPointerEventScope r0, Continuation r1) {
        return consumeUntilUp(r0, r1);
    }

    public static final /* synthetic */ CoroutineStart access$getCoroutineStartForCurrentDispatchBehavior() {
        return getCoroutineStartForCurrentDispatchBehavior();
    }

    public static final /* synthetic */ Function3 access$getNoPressGesture$p() {
        return NoPressGesture;
    }

    private static /* synthetic */ void getCoroutineStartForCurrentDispatchBehavior$annotations() {
    }

    @Deprecated(message = "This flag has been moved to ComposeFoundationFlags and renamed to isDetectTapGesturesImmediateCoroutineDispatchEnabled. For compatibility,  DetectTapGesturesEnableNewDispatchingBehavior controls the new flag (isDetectTapGesturesImmediateCoroutineDispatchEnabled). Please use  isDetectTapGesturesImmediateCoroutineDispatchEnabled instead.", replaceWith = @ReplaceWith(expression = "isDetectTapGesturesImmediateCoroutineDispatchEnabled", imports = {"androidx.compose.foundation.ComposeFoundationFlags.isDetectTapGesturesImmediateCoroutineDispatchEnabled"}))
    public static /* synthetic */ void getDetectTapGesturesEnableNewDispatchingBehavior$annotations() {
    }

    static {
        NoPressGesture = new TapGestureDetectorKt$NoPressGesture$1(null);
    }

    public static /* synthetic */ Object detectTapGestures$default(PointerInputScope r1, Function1 r2, Function1 r3, Function3 r4, Function1 r5, Continuation r6, int r7, Object r8) {
        if ((r7 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r7 & 2) == 0) goto L9;
        r3 = null;
    L9:
        if ((r7 & 4) == 0) goto L12;
        r4 = NoPressGesture;
    L12:
        if ((r7 & 8) == 0) goto L15;
        r5 = null;
    L15:
        return detectTapGestures(r1, r2, r3, r4, r5, r6);
    }

    public static final Object detectTapGestures(PointerInputScope r7, Function1<? super Offset, Unit> r8, Function1<? super Offset, Unit> r9, Function3<? super PressGestureScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> r10, Function1<? super Offset, Unit> r11, Continuation<? super Unit> r12) {
        Object r13 = CoroutineScopeKt.coroutineScope(new C01342(r7, r10, r9, r8, r11, null), r12);
        if (r13 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r13;
    L6:
        return Unit.INSTANCE;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0043 -> B:18:0x0046). Please report as a decompilation issue!!! */
    private static final Object consumeUntilUp(AwaitPointerEventScope r8, Continuation<? super Unit> r9) {
        if ((r9 instanceof C01321) == false) goto L7;
        C01321 r0 = (C01321) r9;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r10 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L13;
        r8 = (AwaitPointerEventScope) r0.L$0;
        ResultKt.throwOnFailure(r10);
    L18:
        PointerEvent r11 = (PointerEvent) r10;
        List r3 = r11.getChanges();
        int r4 = r3.size();
        int r5 = 0;
        int r6 = 0;
    L19:
        if (r6 >= r4) goto L21;
        ((PointerInputChange) r3.get(r6)).consume();
        r6 = r6 + 1;
        goto L19
    L21:
        List r12 = r11.getChanges();
        int r7 = r12.size();
    L22:
        if (r5 >= r7) goto L28;
        if (((PointerInputChange) r12.get(r5)).getPressed() == true) goto L15;
        r5 = r5 + 1;
    L15:
        r0.L$0 = r8;
        r0.label = 1;
        r10 = AwaitPointerEventScope.awaitPointerEvent$default(r8, null, r0, 1, null);
        if (r10 != r1) goto L18;
        return r1;
    L28:
        return Unit.INSTANCE;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r10);
    L7:
        r0 = new C01321(r9);
        goto L8
    }

    private static final Object awaitSecondDown(AwaitPointerEventScope r4, PointerInputChange r5, Continuation<? super PointerInputChange> r6) {
        return r4.withTimeoutOrNull(r4.getViewConfiguration().getDoubleTapTimeoutMillis(), new C01312(r5, null), r6);
    }

    public static /* synthetic */ Object detectTapAndPress$default(PointerInputScope r0, Function3 r1, Function1 r2, Continuation r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = NoPressGesture;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = null;
    L9:
        return detectTapAndPress(r0, r1, r2, r3);
    }

    public static final Object detectTapAndPress(PointerInputScope r6, Function3<? super PressGestureScope, ? super Offset, ? super Continuation<? super Unit>, ? extends Object> r7, Function1<? super Offset, Unit> r8, Continuation<? super Unit> r9) {
        Object r10 = CoroutineScopeKt.coroutineScope(new C01332(r6, r7, r8, new PressGestureScopeImpl((Density) r6), null), r9);
        if (r10 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r10;
    L6:
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Object awaitFirstDown$default(AwaitPointerEventScope r0, boolean r1, Continuation r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = true;
    L6:
        return awaitFirstDown(r0, r1, r2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with PointerEventPass instead.")
    public static final /* synthetic */ Object awaitFirstDown(AwaitPointerEventScope r1, boolean r2, Continuation r3) {
        return awaitFirstDown(r1, r2, PointerEventPass.Main, r3);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0050 -> B:18:0x0053). Please report as a decompilation issue!!! */
    public static final Object awaitFirstDown(AwaitPointerEventScope r7, boolean r8, PointerEventPass r9, Continuation<? super PointerInputChange> r10) {
        if ((r10 instanceof AnonymousClass2) == false) goto L7;
        AnonymousClass2 r0 = (AnonymousClass2) r10;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r11 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L13;
        boolean r12 = r0.Z$0;
        PointerEventPass r13 = (PointerEventPass) r0.L$1;
        AwaitPointerEventScope r14 = (AwaitPointerEventScope) r0.L$0;
        ResultKt.throwOnFailure(r11);
        r8 = r12;
        r7 = r14;
        r9 = r13;
    L18:
        PointerEvent r15 = (PointerEvent) r11;
        if (isChangedToDown$default(r15, r8, false, 2, null) == true) goto L21;
    L15:
        r0.L$0 = r7;
        r0.L$1 = r9;
        r0.Z$0 = r8;
        r0.label = 1;
        r11 = r7.awaitPointerEvent(r9, r0);
        if (r11 != r1) goto L18;
        return r1;
    L21:
        return r15.getChanges().get(0);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r11);
    L7:
        r0 = new AnonymousClass2(r10);
        goto L8
    }

    public static /* synthetic */ Object awaitFirstDown$default(AwaitPointerEventScope r0, boolean r1, PointerEventPass r2, Continuation r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = true;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = PointerEventPass.Main;
    L9:
        return awaitFirstDown(r0, r1, r2, r3);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0050 -> B:18:0x0053). Please report as a decompilation issue!!! */
    public static final Object awaitPrimaryFirstDown(AwaitPointerEventScope r5, boolean r6, PointerEventPass r7, Continuation<? super PointerInputChange> r8) {
        if ((r8 instanceof AnonymousClass1) == false) goto L7;
        AnonymousClass1 r0 = (AnonymousClass1) r8;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L13;
        boolean r10 = r0.Z$0;
        PointerEventPass r11 = (PointerEventPass) r0.L$1;
        AwaitPointerEventScope r12 = (AwaitPointerEventScope) r0.L$0;
        ResultKt.throwOnFailure(r9);
        r6 = r10;
        r5 = r12;
        r7 = r11;
    L18:
        PointerEvent r13 = (PointerEvent) r9;
        if (isChangedToDown(r13, r6, true) == true) goto L21;
    L15:
        r0.L$0 = r5;
        r0.L$1 = r7;
        r0.Z$0 = r6;
        r0.label = 1;
        r9 = r5.awaitPointerEvent(r7, r0);
        if (r9 != r1) goto L18;
        return r1;
    L21:
        return r13.getChanges().get(0);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r9);
    L7:
        r0 = new AnonymousClass1(r8);
        goto L8
    }

    public static /* synthetic */ Object awaitPrimaryFirstDown$default(AwaitPointerEventScope r0, boolean r1, PointerEventPass r2, Continuation r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = true;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = PointerEventPass.Main;
    L9:
        return awaitPrimaryFirstDown(r0, r1, r2, r3);
    }

    public static /* synthetic */ boolean isChangedToDown$default(PointerEvent r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = TapGestureDetector_androidKt.firstDownRefersToPrimaryMouseButtonOnly();
    L6:
        return isChangedToDown(r0, r1, r2);
    }

    public static final boolean isChangedToDown(PointerEvent r5, boolean r6, boolean r7) {
        if (r7 == false) goto L13;
        List r8 = r5.getChanges();
        int r1 = r8.size();
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L11;
        if (PointerType.equals-impl0(((PointerInputChange) r8.get(r2)).getType-T8wyACA(), PointerType.Companion.getMouse-T8wyACA()) == false) goto L13;
        r2 = r2 + 1;
        goto L5
    L11:
        if (PointerEvent_androidKt.isPrimaryPressed-aHzCx-E(r5.getButtons-ry648PA()) == true) goto L13;
        return false;
    L13:
        List r9 = r5.getChanges();
        int r10 = r9.size();
        int r3 = 0;
    L14:
        if (r3 >= r10) goto L22;
        PointerInputChange r4 = (PointerInputChange) r9.get(r3);
        if (r6 == false) goto L18;
        boolean r11 = PointerEventKt.changedToDown(r4);
    L19:
        if (r11 == false) goto L20;
        r3 = r3 + 1;
        goto L14
    L20:
        return false;
    L18:
        r11 = PointerEventKt.changedToDownIgnoreConsumed(r4);
        goto L19
    L22:
        return true;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with PointerEventPass instead.")
    public static final /* synthetic */ Object waitForUpOrCancellation(AwaitPointerEventScope r1, Continuation r2) {
        return waitForUpOrCancellation(r1, PointerEventPass.Main, r2);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c8 -> B:13:0x0038). Please report as a decompilation issue!!! */
    public static final Object waitForUpOrCancellation(AwaitPointerEventScope r17, PointerEventPass r18, Continuation<? super PointerInputChange> r19) {
        if ((r19 instanceof C01382) == false) goto L7;
        C01382 r1 = (C01382) r19;
        if ((r1.label & Integer.MIN_VALUE) == 0) goto L7;
        r1.label -= Integer.MIN_VALUE;
    L8:
        Object r0 = r1.result;
        Object r2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r3 = r1.label;
        if (r3 == 0) goto L17;
        if (r3 == 1) goto L16;
        if (r3 != 2) goto L15;
        PointerEventPass r4 = (PointerEventPass) r1.L$1;
        AwaitPointerEventScope r8 = (AwaitPointerEventScope) r1.L$0;
        ResultKt.throwOnFailure(r0);
    L13:
        PointerEventPass r16 = r4;
        C01382 r5 = r1;
        PointerEventPass r6 = r16;
        List r7 = ((PointerEvent) r0).getChanges();
        int r9 = r7.size();
        int r10 = 0;
    L39:
        if (r10 >= r9) goto L44;
        if (((PointerInputChange) r7.get(r10)).isConsumed() == true) goto L42;
        r10 = r10 + 1;
        goto L39
    L42:
        return null;
    L44:
        AwaitPointerEventScope r11 = r8;
    L18:
        r5.L$0 = r11;
        r5.L$1 = r6;
        r5.label = 1;
        Object r12 = r11.awaitPointerEvent(r6, r5);
        if (r12 == r2) goto L37;
        r8 = r11;
        r0 = r12;
        C01382 r110 = r5;
        r4 = r6;
        r1 = r110;
    L22:
        PointerEvent r13 = (PointerEvent) r0;
        List r14 = r13.getChanges();
        int r15 = r14.size();
        int r111 = 0;
    L23:
        if (r111 >= r15) goto L47;
        if (PointerEventKt.changedToUp((PointerInputChange) r14.get(r111)) == false) goto L26;
        r111 = r111 + 1;
        goto L23
    L26:
        List r20 = r13.getChanges();
        int r21 = r20.size();
        int r112 = 0;
    L27:
        if (r112 >= r21) goto L35;
        PointerInputChange r113 = (PointerInputChange) r20.get(r112);
        if (r113.isConsumed() == true) goto L34;
        if (PointerEventKt.isOutOfBounds-jwHxaWs(r113, r8.getSize-YbymL2g(), r8.getExtendedTouchPadding-NH-jbRc()) == true) goto L34;
        r112 = r112 + 1;
    L34:
        return null;
    L35:
        PointerEventPass r22 = PointerEventPass.Final;
        r1.L$0 = r8;
        r1.L$1 = r4;
        r1.label = 2;
        r0 = r8.awaitPointerEvent(r22, r1);
        if (r0 != r2) goto L13;
    L47:
        return r13.getChanges().get(0);
    L37:
        return r2;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        r4 = (PointerEventPass) r1.L$1;
        r8 = (AwaitPointerEventScope) r1.L$0;
        ResultKt.throwOnFailure(r0);
        goto L22
    L17:
        ResultKt.throwOnFailure(r0);
        r11 = r17;
        r5 = r1;
        r6 = r18;
    L7:
        r1 = new C01382(r19);
        goto L8
    }

    public static /* synthetic */ Object waitForUpOrCancellation$default(AwaitPointerEventScope r0, PointerEventPass r1, Continuation r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = PointerEventPass.Main;
    L6:
        return waitForUpOrCancellation(r0, r1, r2);
    }

    public static final Object waitForLongPress(AwaitPointerEventScope r7, PointerEventPass r8, Continuation<? super LongPressResult> r9) {
        if ((r9 instanceof C01361) == false) goto L7;
        C01361 r0 = (C01361) r9;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r10 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L16;
        if (r2 != 1) goto L15;
        Ref.ObjectRef r11 = (Ref.ObjectRef) r0.L$0;
        ResultKt.throwOnFailure(r10);     // Catch: PointerEventTimeoutCancellationException -> L23
    L21:
        return r11.element;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        ResultKt.throwOnFailure(r10);
        Ref.ObjectRef r12 = new Ref.ObjectRef();
        r12.element = LongPressResult.Canceled.INSTANCE;
        long r4 = r7.getViewConfiguration().getLongPressTimeoutMillis();     // Catch: PointerEventTimeoutCancellationException -> L23
        C01372 r3 = new C01372(r8, r12, null);     // Catch: PointerEventTimeoutCancellationException -> L23
        r0.L$0 = r12;     // Catch: PointerEventTimeoutCancellationException -> L23
        r0.label = 1;     // Catch: PointerEventTimeoutCancellationException -> L23
        if (r7.withTimeout(r4, r3, r0) != r1) goto L20;
        return r1;
    L20:
        r11 = r12;
    L24:
        return LongPressResult.Success.INSTANCE;
    L7:
        r0 = new C01361(r9);
        goto L8
    }

    public static /* synthetic */ Object waitForLongPress$default(AwaitPointerEventScope r0, PointerEventPass r1, Continuation r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = PointerEventPass.Main;
    L6:
        return waitForLongPress(r0, r1, r2);
    }

    public static final void setDetectTapGesturesEnableNewDispatchingBehavior(boolean r1) {
        ComposeFoundationFlags r0 = ComposeFoundationFlags.INSTANCE;
        ComposeFoundationFlags.isDetectTapGesturesImmediateCoroutineDispatchEnabled = r1;
    }

    public static final boolean getDetectTapGesturesEnableNewDispatchingBehavior() {
        return ComposeFoundationFlags.isDetectTapGesturesImmediateCoroutineDispatchEnabled;
    }

    private static final CoroutineStart getCoroutineStartForCurrentDispatchBehavior() {
        if (ComposeFoundationFlags.isDetectTapGesturesImmediateCoroutineDispatchEnabled == false) goto L7;
        return CoroutineStart.UNDISPATCHED;
    L7:
        return CoroutineStart.DEFAULT;
    }

    static /* synthetic */ Job launchAwaitingReset$default(CoroutineScope r0, Job r1, CoroutineStart r2, Function2 r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = getCoroutineStartForCurrentDispatchBehavior();
    L6:
        return launchAwaitingReset(r0, r1, r2, r3);
    }

    private static final Job launchAwaitingReset(CoroutineScope r8, Job r9, CoroutineStart r10, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> r11) {
        return BuildersKt.launch$default(r8, null, r10, new C01351(r9, r11, null), 1, null);
    }
}
