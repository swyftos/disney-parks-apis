package androidx.compose.foundation.gestures;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerEventType;
import androidx.compose.ui.input.pointer.PointerEvent_androidKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.Density;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelResult;

/* JADX INFO: compiled from: Transformable.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u001a:\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u001a(\u0010\f\u001a\u00020\r*\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u0014\u001a\u001a\u0010\u0015\u001a\u00020\t*\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u0017\u001a\u001c\u0010\u0018\u001a\u0004\u0018\u00010\t*\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u0017\u001a<\u0010\u0019\u001a\u00020\r*\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\bH\u0082@¢\u0006\u0002\u0010\u001b\"\u000e\u0010\n\u001a\u00020\u000bX\u0080T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"transformable", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/gestures/TransformableState;", "lockRotationOnZoomPan", "", "enabled", "canPan", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "SCROLL_FACTOR", "", "detectZoomByCtrlMouseScroll", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "channel", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/compose/foundation/gestures/TransformEvent;", "scrollConfig", "Landroidx/compose/foundation/gestures/ScrollConfig;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlinx/coroutines/channels/Channel;Landroidx/compose/foundation/gestures/ScrollConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitFirstCtrlMouseScroll", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;Landroidx/compose/foundation/gestures/ScrollConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitCtrlMouseScrollOrNull", "detectZoom", "panZoomLock", "(Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;ZLkotlinx/coroutines/channels/Channel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TransformableKt {
    public static final float SCROLL_FACTOR = 545.0f;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableKt$awaitCtrlMouseScrollOrNull$1, reason: invalid class name */
    /* JADX INFO: compiled from: Transformable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableKt", f = "Transformable.kt", i = {0, 0}, l = {312}, m = "awaitCtrlMouseScrollOrNull", n = {"$this$awaitCtrlMouseScrollOrNull", "scrollConfig"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return TransformableKt.access$awaitCtrlMouseScrollOrNull(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableKt$awaitFirstCtrlMouseScroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Transformable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableKt", f = "Transformable.kt", i = {0, 0}, l = {299}, m = "awaitFirstCtrlMouseScroll", n = {"$this$awaitFirstCtrlMouseScroll", "scrollConfig"}, s = {"L$0", "L$1"})
    static final class C01391 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01391(Continuation<? super C01391> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return TransformableKt.access$awaitFirstCtrlMouseScroll(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableKt$detectZoom$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Transformable.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableKt", f = "Transformable.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {337, 339, 385}, m = "detectZoom", n = {"$this$detectZoom", "channel", "canPan", "panZoomLock", "rotation", "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "$this$detectZoom", "channel", "canPan", "panZoomLock", "rotation", "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "$this$detectZoom", "channel", "canPan", "event", "panZoomLock", "rotation", "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "canceled"}, s = {"L$0", "L$1", "L$2", "Z$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "L$0", "L$1", "L$2", "Z$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "L$0", "L$1", "L$2", "L$3", "Z$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "I$2"})
    static final class C01401 extends ContinuationImpl {
        float F$0;
        float F$1;
        float F$2;
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C01401(Continuation<? super C01401> r1) {
            super(r1);
        }

        public final Object invokeSuspend(Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return TransformableKt.access$detectZoom(null, false, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformableKt$detectZoomByCtrlMouseScroll$2, reason: invalid class name */
    /* JADX INFO: compiled from: Transformable.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.TransformableKt$detectZoomByCtrlMouseScroll$2", f = "Transformable.kt", i = {0, 1}, l = {272, 284}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "$this$awaitPointerEventScope"}, s = {"L$0", "L$0"})
    static final class AnonymousClass2 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Channel<TransformEvent> $channel;
        final /* synthetic */ CoroutineContext $currentContext;
        final /* synthetic */ ScrollConfig $scrollConfig;
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(CoroutineContext r1, ScrollConfig r2, Channel<TransformEvent> r3, Continuation<? super AnonymousClass2> r4) {
            this.$currentContext = r1;
            this.$scrollConfig = r2;
            this.$channel = r3;
            super(2, r4);
        }

        public final Continuation<Unit> create(Object r4, Continuation<?> r5) {
            Continuation<Unit> r0 = new AnonymousClass2(this.$currentContext, this.$scrollConfig, this.$channel, r5);
            r0.L$0 = r4;
            return r0;
        }

        public final Object invoke(AwaitPointerEventScope r1, Continuation<? super Unit> r2) {
            return create(r1, r2).invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
            return invoke((AwaitPointerEventScope) r1, (Continuation) r2);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0090 -> B:26:0x0093). Please report as a decompilation issue!!! */
        public final Object invokeSuspend(Object r13) {
            Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int r1 = this.label;
            if (r1 == 0) goto L16;
            if (r1 == 1) goto L11;
            if (r1 != 2) goto L10;
            AwaitPointerEventScope r2 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r13);     // Catch: Throwable -> L14
        L26:
            Offset r14 = (Offset) r13;     // Catch: Throwable -> L14
            if (r14 == null) goto L30;
            long r4 = r14.unbox-impl();     // Catch: Throwable -> L14
        L23:
            this.$channel.trySend-JP2dKIU(new TransformEvent.TransformDelta((float) Math.pow(2.0f, Float.intBitsToFloat((int) (r4 & 4294967295L)) / 545.0f), Offset.Companion.getZero-F1C5BW0(), 0.0f, null));     // Catch: Throwable -> L14
            this.L$0 = r2;     // Catch: Throwable -> L14
            this.label = 2;     // Catch: Throwable -> L14
            r13 = TransformableKt.access$awaitCtrlMouseScrollOrNull(r2, this.$scrollConfig, (Continuation) this);     // Catch: Throwable -> L14
            if (r13 != r0) goto L26;
        L25:
            return r0;
        L30:
            this.$channel.trySend-JP2dKIU(TransformEvent.TransformStopped.INSTANCE);
        L18:
            if (JobKt.isActive(this.$currentContext) == false) goto L34;
            this.L$0 = r2;     // Catch: Throwable -> L14
            this.label = 1;     // Catch: Throwable -> L14
            r13 = TransformableKt.access$awaitFirstCtrlMouseScroll(r2, this.$scrollConfig, (Continuation) this);     // Catch: Throwable -> L14
            if (r13 == r0) goto L25;
        L22:
            r4 = ((Offset) r13).unbox-impl();     // Catch: Throwable -> L14
            this.$channel.trySend-JP2dKIU(TransformEvent.TransformStarted.INSTANCE);     // Catch: Throwable -> L14
            goto L23
        L34:
            return Unit.INSTANCE;
        L10:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L11:
            r2 = (AwaitPointerEventScope) this.L$0;
            ResultKt.throwOnFailure(r13);     // Catch: Throwable -> L14
            goto L22
        L16:
            ResultKt.throwOnFailure(r13);
            r2 = (AwaitPointerEventScope) this.L$0;
        L14:
            th = move-exception;
            this.$channel.trySend-JP2dKIU(TransformEvent.TransformStopped.INSTANCE);
            throw th;
        }
    }

    public static /* synthetic */ boolean $r8$lambda$zxip39FZvo6KTch7ba9sbf_yEsY(Offset r0) {
        return transformable$lambda$0(r0);
    }

    public static final /* synthetic */ Object access$awaitCtrlMouseScrollOrNull(AwaitPointerEventScope r0, ScrollConfig r1, Continuation r2) {
        return awaitCtrlMouseScrollOrNull(r0, r1, r2);
    }

    public static final /* synthetic */ Object access$awaitFirstCtrlMouseScroll(AwaitPointerEventScope r0, ScrollConfig r1, Continuation r2) {
        return awaitFirstCtrlMouseScroll(r0, r1, r2);
    }

    public static final /* synthetic */ Object access$detectZoom(AwaitPointerEventScope r0, boolean r1, Channel r2, Function1 r3, Continuation r4) {
        return detectZoom(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ Object access$detectZoomByCtrlMouseScroll(PointerInputScope r0, Channel r1, ScrollConfig r2, Continuation r3) {
        return detectZoomByCtrlMouseScroll(r0, r1, r2, r3);
    }

    private static final boolean transformable$lambda$0(Offset r0) {
        return true;
    }

    public static /* synthetic */ Modifier transformable$default(Modifier r0, TransformableState r1, boolean r2, boolean r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = false;
    L6:
        if ((r4 & 4) == 0) goto L9;
        r3 = true;
    L9:
        return transformable(r0, r1, r2, r3);
    }

    public static final Modifier transformable(Modifier r1, TransformableState r2, boolean r3, boolean r4) {
        return transformable(r1, r2, new TransformableKt$$ExternalSyntheticLambda0(), r3, r4);
    }

    public static /* synthetic */ Modifier transformable$default(Modifier r0, TransformableState r1, Function1 r2, boolean r3, boolean r4, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L6;
        r3 = false;
    L6:
        if ((r5 & 8) == 0) goto L9;
        r4 = true;
    L9:
        return transformable(r0, r1, r2, r3, r4);
    }

    public static final Modifier transformable(Modifier r1, TransformableState r2, Function1<? super Offset, Boolean> r3, boolean r4, boolean r5) {
        return r1.then(new TransformableElement(r2, r3, r4, r5));
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004b -> B:18:0x004e). Please report as a decompilation issue!!! */
    private static final Object awaitFirstCtrlMouseScroll(AwaitPointerEventScope r5, ScrollConfig r6, Continuation<? super Offset> r7) {
        if ((r7 instanceof C01391) == false) goto L7;
        C01391 r0 = (C01391) r7;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L13;
        ScrollConfig r9 = (ScrollConfig) r0.L$1;
        AwaitPointerEventScope r10 = (AwaitPointerEventScope) r0.L$0;
        ResultKt.throwOnFailure(r8);
        r6 = r9;
        r5 = r10;
    L18:
        Offset r11 = (Offset) r8;
        if (r11 != null) goto L20;
    L15:
        r0.L$0 = r5;
        r0.L$1 = r6;
        r0.label = 1;
        r8 = awaitCtrlMouseScrollOrNull(r5, r6, r0);
        if (r8 != r1) goto L18;
        return r1;
    L20:
        return r11;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r8);
    L7:
        r0 = new C01391(r7);
        goto L8
    }

    private static final Object awaitCtrlMouseScrollOrNull(AwaitPointerEventScope r5, ScrollConfig r6, Continuation<? super Offset> r7) {
        if ((r7 instanceof AnonymousClass1) == false) goto L7;
        AnonymousClass1 r0 = (AnonymousClass1) r7;
        if ((r0.label & Integer.MIN_VALUE) == 0) goto L7;
        r0.label -= Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r2 = r0.label;
        if (r2 == 0) goto L14;
        if (r2 != 1) goto L13;
        r6 = (ScrollConfig) r0.L$1;
        r5 = (AwaitPointerEventScope) r0.L$0;
        ResultKt.throwOnFailure(r8);
    L17:
        PointerEvent r9 = (PointerEvent) r8;
        if (PointerEvent_androidKt.isCtrlPressed-5xRPYO0(r9.getKeyboardModifiers-k7X9c1A()) == true) goto L20;
    L30:
        return null;
    L20:
        if (PointerEventType.equals-impl0(r9.getType-7fucELk(), PointerEventType.Companion.getScroll-7fucELk()) == false) goto L30;
        long r10 = r6.mo582calculateMouseWheelScroll8xgXZGE((Density) r5, r9, r5.getSize-YbymL2g());
        if (Offset.equals-impl0(r10, Offset.Companion.getZero-F1C5BW0()) == false) goto L25;
        return null;
    L25:
        List r11 = r9.getChanges();
        int r3 = r11.size();
        int r4 = 0;
    L26:
        if (r4 >= r3) goto L29;
        ((PointerInputChange) r11.get(r4)).consume();
        r4 = r4 + 1;
        goto L26
    L29:
        return Offset.box-impl(r10);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        ResultKt.throwOnFailure(r8);
        r0.L$0 = r5;
        r0.L$1 = r6;
        r0.label = 1;
        r8 = AwaitPointerEventScope.awaitPointerEvent$default(r5, null, r0, 1, null);
        if (r8 != r1) goto L17;
        return r1;
    L7:
        r0 = new AnonymousClass1(r7);
        goto L8
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0298 -> B:83:0x02a5). Please report as a decompilation issue!!! */
    private static final Object detectZoom(AwaitPointerEventScope r29, boolean r30, Channel<TransformEvent> r31, Function1<? super Offset, Boolean> r32, Continuation<? super Unit> r33) {
        if ((r33 instanceof C01401) == false) goto L7;
        C01401 r1 = (C01401) r33;
        if ((r1.label & Integer.MIN_VALUE) == 0) goto L7;
        r1.label -= Integer.MIN_VALUE;
    L8:
        C01401 r5 = r1;
        Object r0 = r5.result;
        Object r2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r3 = r5.label;
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L17;
        if (r3 == 2) goto L16;
        if (r3 != 3) goto L15;
        int r4 = r5.I$2;
        int r6 = r5.I$1;
        float r7 = r5.F$2;
        int r8 = r5.I$0;
        long r14 = r5.J$0;
        float r9 = r5.F$1;
        float r10 = r5.F$0;
        boolean r11 = r5.Z$0;
        PointerEvent r13 = (PointerEvent) r5.L$3;
        Function1<? super Offset, Boolean> r12 = (Function1) r5.L$2;
        Channel<TransformEvent> r15 = (Channel) r5.L$1;
        AwaitPointerEventScope r16 = (AwaitPointerEventScope) r5.L$0;
        ResultKt.throwOnFailure(r0);
        float r17 = r9;
        Channel<TransformEvent> r18 = r15;
        AwaitPointerEventScope r19 = r16;
        Function1<? super Offset, Boolean> r110 = r12;
        boolean r111 = r11;
        C01401 r112 = r5;
        Object r20 = r0;
    L83:
        List r21 = ((PointerEvent) r20).getChanges();
        int r22 = r21.size();
        Object r113 = r2;
        int r23 = 0;
    L84:
        if (r23 >= r22) goto L90;
        if (((PointerInputChange) r21.get(r23)).isConsumed() == true) goto L87;
        r23 = r23 + 1;
        goto L84
    L87:
        if (r8 != 0) goto L90;
        boolean r24 = true;
    L91:
        if (r4 != 0) goto L100;
        if (r24 == true) goto L100;
        List r25 = r13.getChanges();
        int r26 = r25.size();
        int r27 = 0;
    L94:
        if (r27 >= r26) goto L100;
        if (((PointerInputChange) r25.get(r27)).getPressed() == true) goto L97;
        r27 = r27 + 1;
        goto L94
    L97:
        int r28 = r6;
        float r34 = r7;
        int r35 = r8;
        r5 = r112;
        AwaitPointerEventScope r114 = r19;
        r2 = r113;
        Channel<TransformEvent> r115 = r18;
        long r36 = r14;
    L22:
        r5.L$0 = r114;
        r5.L$1 = r115;
        r5.L$2 = r110;
        r5.L$3 = null;
        r5.Z$0 = r111;
        r5.F$0 = r10;
        r5.F$1 = r17;
        r5.J$0 = r36;
        r5.I$0 = r35;
        r5.F$2 = r34;
        r5.I$1 = r28;
        r5.label = 2;
        r0 = AwaitPointerEventScope.awaitPointerEvent$default(r114, null, r5, 1, null);
        if (r0 == r2) goto L81;
        float r210 = r10;
        float r37 = r17;
        Channel<TransformEvent> r38 = r115;
        float r116 = r210;
        AwaitPointerEventScope r211 = r114;
        Function1<? super Offset, Boolean> r117 = r110;
        AwaitPointerEventScope r118 = r211;
    L26:
        PointerEvent r39 = (PointerEvent) r0;
        List r119 = r39.getChanges();
        int r120 = r119.size();
        int r310 = r28;
        int r40 = 0;
    L27:
        if (r40 >= r120) goto L32;
        if (((PointerInputChange) r119.get(r40)).isConsumed() == true) goto L30;
        r40 = r40 + 1;
        goto L27
    L30:
        r4 = 1;
    L33:
        if (r4 != 0) goto L78;
        float r212 = TransformGestureDetectorKt.calculateZoom(r39);
        float r121 = TransformGestureDetectorKt.calculateRotation(r39);
        float r311 = r37;
        float r312 = r116;
        long r41 = TransformGestureDetectorKt.calculatePan(r39);
        if (r35 != 0) goto L53;
        float r122 = r311 * r212;
        float r123 = r312 + r121;
        long r42 = Offset.plus-MK-Hz9U(r36, r41);
        int r213 = r35;
        float r124 = TransformGestureDetectorKt.calculateCentroidSize(r39, false);
        float r43 = Math.abs(1 - r122) * r124;
        float r44 = Math.abs(((3.1415927f * r123) * r124) / 180.0f);
        float r125 = Offset.getDistance-impl(r42);
        if (r43 <= r34) goto L39;
    L47:
        if (r111 == true) goto L49;
    L51:
        int r45 = 0;
    L52:
        r38.trySend-JP2dKIU(TransformEvent.TransformStarted.INSTANCE);
        int r46 = 1;
    L46:
        long r126 = r42;
    L54:
        if (r46 == 0) goto L76;
        if (r45 == 0) goto L57;
        float r214 = 0.0f;
    L59:
        if (r214 == 0.0f) goto L61;
        C01401 r215 = r5;
    L69:
        r38.trySend-JP2dKIU(new TransformEvent.TransformDelta(r212, r41, r214, null));
    L70:
        List r47 = r39.getChanges();
        int r48 = r47.size();
        int r49 = 0;
    L71:
        if (r49 >= r48) goto L77;
        PointerInputChange r127 = (PointerInputChange) r47.get(r49);
        if (PointerEventKt.positionChanged(r127) == false) goto L75;
        r127.consume();
    L75:
        r49 = r49 + 1;
    L77:
        r14 = r126;
        float r50 = r122;
        r10 = r123;
    L79:
        PointerEventPass r51 = PointerEventPass.Final;
        r112 = r215;
        r112.L$0 = r118;
        r112.L$1 = r38;
        r112.L$2 = r117;
        r112.L$3 = r39;
        r112.Z$0 = r111;
        r112.F$0 = r10;
        r112.F$1 = r50;
        r112.J$0 = r14;
        r112.I$0 = r46;
        r112.F$2 = r34;
        r112.I$1 = r45;
        r112.I$2 = r4;
        r112.label = 3;
        r20 = r118.awaitPointerEvent(r51, r112);
        if (r20 == r2) goto L81;
        float r128 = r50;
        r7 = r34;
        r6 = r45;
        r8 = r46;
        r18 = r38;
        r17 = r128;
        r19 = r118;
        r110 = r117;
        r13 = r39;
        goto L83
    L61:
        if (r212 != 1.0f) goto L67;
        r215 = r5;
        if (Offset.equals-impl0(r41, Offset.Companion.getZero-F1C5BW0()) == true) goto L70;
        if (((Boolean) r117.invoke(Offset.box-impl(r41))).booleanValue() == false) goto L70;
    L67:
        r215 = r5;
        goto L69
    L57:
        r214 = r121;
        goto L59
    L76:
        r215 = r5;
        goto L77
    L49:
        if (r44 >= r34) goto L51;
        r45 = 1;
        goto L52
    L39:
        if (r44 > r34) goto L47;
        if (r125 > r34) goto L43;
    L45:
        r45 = r310;
        r46 = r213;
        goto L46
    L43:
        if (((Boolean) r117.invoke(Offset.box-impl(r41))).booleanValue() == false) goto L45;
    L53:
        r122 = r311;
        r123 = r312;
        r126 = r36;
        r46 = r35;
        r45 = r310;
        goto L54
    L78:
        int r216 = r35;
        r215 = r5;
        ChannelResult.box-impl(r38.trySend-JP2dKIU(TransformEvent.TransformStopped.INSTANCE));
        r50 = r37;
        r10 = r116;
        r14 = r36;
        r46 = r216;
        r45 = r310;
        goto L79
    L32:
        r4 = 0;
    L81:
        return r2;
    L100:
        return Unit.INSTANCE;
    L90:
        r24 = false;
        goto L91
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        r28 = r5.I$1;
        r34 = r5.F$2;
        r35 = r5.I$0;
        r36 = r5.J$0;
        float r52 = r5.F$1;
        float r53 = r5.F$0;
        boolean r129 = r5.Z$0;
        Function1<? super Offset, Boolean> r130 = (Function1) r5.L$2;
        Channel<TransformEvent> r131 = (Channel) r5.L$1;
        AwaitPointerEventScope r132 = (AwaitPointerEventScope) r5.L$0;
        ResultKt.throwOnFailure(r0);
        r37 = r52;
        r38 = r131;
        r111 = r129;
        r116 = r53;
        r117 = r130;
        r118 = r132;
        goto L26
    L17:
        r28 = r5.I$1;
        r34 = r5.F$2;
        r35 = r5.I$0;
        r36 = r5.J$0;
        r17 = r5.F$1;
        r10 = r5.F$0;
        boolean r133 = r5.Z$0;
        r110 = (Function1) r5.L$2;
        Channel<TransformEvent> r134 = (Channel) r5.L$1;
        r114 = (AwaitPointerEventScope) r5.L$0;
        ResultKt.throwOnFailure(r0);
        r111 = r133;
        r115 = r134;
        goto L22
    L18:
        ResultKt.throwOnFailure(r0);
        long r54 = Offset.Companion.getZero-F1C5BW0();
        float r55 = r29.getViewConfiguration().getTouchSlop();
        r5.L$0 = r29;
        r115 = r31;
        r5.L$1 = r115;
        r110 = r32;
        r5.L$2 = r110;
        r111 = r30;
        r5.Z$0 = r111;
        r5.F$0 = 0.0f;
        r5.F$1 = 1.0f;
        r5.J$0 = r54;
        r5.I$0 = 0;
        r5.F$2 = r55;
        r5.I$1 = 0;
        r5.label = 1;
        if (TapGestureDetectorKt.awaitFirstDown$default(r29, false, null, r5, 2, null) == r2) goto L81;
        r34 = r55;
        r36 = r54;
        r28 = 0;
        r35 = 0;
        r17 = 1.0f;
        r10 = 0.0f;
        r114 = r29;
    L7:
        r1 = new C01401(r33);
        goto L8
    }

    private static final Object detectZoomByCtrlMouseScroll(PointerInputScope r3, Channel<TransformEvent> r4, ScrollConfig r5, Continuation<? super Unit> r6) {
        Object r7 = r3.awaitPointerEventScope(new AnonymousClass2(r6.getContext(), r5, r4, null), r6);
        if (r7 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L6;
        return r7;
    L6:
        return Unit.INSTANCE;
    }
}
