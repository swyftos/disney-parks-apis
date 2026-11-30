package androidx.activity;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: PipHintTracker.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Landroid/graphics/Rect;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1", f = "PipHintTracker.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
final class PipHintTrackerKt$trackPipAnimationHintView$flow$1 extends SuspendLambda implements Function2<ProducerScope<? super Rect>, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $view;
    private /* synthetic */ Object L$0;
    int label;

    public static /* synthetic */ void $r8$lambda$EzNCIbjtfjz3Ar8jZpBbve6Davg(ProducerScope r0, View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
        invokeSuspend$lambda$0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9);
    }

    public static /* synthetic */ void $r8$lambda$noXGr5XZ6ZQiw0NE_bFNhh3sxIQ(ProducerScope r0, View r1) {
        invokeSuspend$lambda$1(r0, r1);
    }

    PipHintTrackerKt$trackPipAnimationHintView$flow$1(View r1, Continuation<? super PipHintTrackerKt$trackPipAnimationHintView$flow$1> r2) {
        this.$view = r1;
        super(2, r2);
    }

    public final Continuation<Unit> create(Object r2, Continuation<?> r3) {
        Continuation<Unit> r0 = new PipHintTrackerKt$trackPipAnimationHintView$flow$1(this.$view, r3);
        r0.L$0 = r2;
        return r0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2) {
        return invoke((ProducerScope) r1, (Continuation) r2);
    }

    public final Object invoke(ProducerScope<? super Rect> r1, Continuation<? super Unit> r2) {
        return create(r1, r2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1] */
    public final Object invokeSuspend(Object r8) {
        Object r0 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int r1 = this.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        ResultKt.throwOnFailure(r8);
    L15:
        return Unit.INSTANCE;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        ResultKt.throwOnFailure(r8);
        final ProducerScope r9 = (ProducerScope) this.L$0;
        final View.OnLayoutChangeListener r2 = new PipHintTrackerKt$trackPipAnimationHintView$flow$1$$ExternalSyntheticLambda0(r9);
        final View r3 = this.$view;
        final ViewTreeObserver.OnScrollChangedListener r4 = new PipHintTrackerKt$trackPipAnimationHintView$flow$1$$ExternalSyntheticLambda1(r9, r3);
        final View r5 = this.$view;
        final ?? r6 = new PipHintTrackerKt$trackPipAnimationHintView$flow$1$attachStateChangeListener$1(r9, r5, r4, r2);
        if (this.$view.isAttachedToWindow() == false) goto L11;
        r9.trySend-JP2dKIU(PipHintTrackerKt.access$trackPipAnimationHintView$positionInWindow(this.$view));
        this.$view.getViewTreeObserver().addOnScrollChangedListener(r4);
        this.$view.addOnLayoutChangeListener(r2);
    L11:
        this.$view.addOnAttachStateChangeListener((View.OnAttachStateChangeListener) r6);
        final View r7 = this.$view;
        this.label = 1;
        if (ProduceKt.awaitClose(r9, new AnonymousClass1(r7, r4, r2, r6), (Continuation) this) != r0) goto L15;
        return r0;
    }

    private static final void invokeSuspend$lambda$0(ProducerScope r0, View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
        if (r2 != r6) goto L8;
        if (r4 != r8) goto L8;
        if (r3 != r7) goto L8;
        if (r5 != r9) goto L8;
        return;
    L8:
        Intrinsics.checkNotNullExpressionValue(r1, "v");
        r0.trySend-JP2dKIU(PipHintTrackerKt.access$trackPipAnimationHintView$positionInWindow(r1));
    }

    private static final void invokeSuspend$lambda$1(ProducerScope r0, View r1) {
        r0.trySend-JP2dKIU(PipHintTrackerKt.access$trackPipAnimationHintView$positionInWindow(r1));
    }
}
