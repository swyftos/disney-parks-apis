package com.adobe.marketing.mobile.services.ui.floatingbutton.views;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: FloatingButton.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$2$1", f = "FloatingButton.kt", i = {}, l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_MOVED_REGION}, m = "invokeSuspend", n = {}, s = {})
final class FloatingButtonKt$FloatingButton$1$2$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $fbHeightDp;
    final /* synthetic */ float $fbWidthDp;
    final /* synthetic */ MutableState<Dp> $heightDp;
    final /* synthetic */ MutableState<Offset> $offsetState;
    final /* synthetic */ Function1<Offset, Unit> $onDragFinished;
    final /* synthetic */ MutableState<Dp> $widthDp;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingButtonKt$FloatingButton$1$2$1(Function1<? super Offset, Unit> function1, MutableState<Offset> mutableState, MutableState<Dp> mutableState2, float f, MutableState<Dp> mutableState3, float f2, Continuation<? super FloatingButtonKt$FloatingButton$1$2$1> continuation) {
        super(2, continuation);
        this.$onDragFinished = function1;
        this.$offsetState = mutableState;
        this.$widthDp = mutableState2;
        this.$fbWidthDp = f;
        this.$heightDp = mutableState3;
        this.$fbHeightDp = f2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> floatingButtonKt$FloatingButton$1$2$1 = new FloatingButtonKt$FloatingButton$1$2$1(this.$onDragFinished, this.$offsetState, this.$widthDp, this.$fbWidthDp, this.$heightDp, this.$fbHeightDp, continuation);
        floatingButtonKt$FloatingButton$1$2$1.L$0 = obj;
        return floatingButtonKt$FloatingButton$1$2$1;
    }

    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return create(pointerInputScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
            final Function1<Offset, Unit> function1 = this.$onDragFinished;
            final MutableState<Offset> mutableState = this.$offsetState;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$2$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m175invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m175invoke() {
                    function1.invoke(mutableState.getValue());
                }
            };
            final MutableState<Offset> mutableState2 = this.$offsetState;
            final MutableState<Dp> mutableState3 = this.$widthDp;
            final float f = this.$fbWidthDp;
            final MutableState<Dp> mutableState4 = this.$heightDp;
            final float f2 = this.$fbHeightDp;
            this.label = 1;
            if (DragGestureDetectorKt.detectDragGestures$default(pointerInputScope, (Function1) null, function0, (Function0) null, new Function2<PointerInputChange, Offset, Unit>() { // from class: com.adobe.marketing.mobile.services.ui.floatingbutton.views.FloatingButtonKt$FloatingButton$1$2$1.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m176invokeUv8p0NA((PointerInputChange) obj2, ((Offset) obj3).unbox-impl());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
                public final void m176invokeUv8p0NA(PointerInputChange pointerInputChange, long j) {
                    Intrinsics.checkNotNullParameter(pointerInputChange, "change");
                    PointerEventKt.consumeAllChanges(pointerInputChange);
                    mutableState2.setValue(Offset.box-impl(OffsetKt.Offset(RangesKt.coerceIn(Offset.getX-impl(((Offset) mutableState2.getValue()).unbox-impl()) + Offset.getX-impl(j), 0.0f, pointerInputScope.toPx-0680j_4(Dp.constructor-impl(((Dp) mutableState3.getValue()).unbox-impl() - f))), RangesKt.coerceIn(Offset.getY-impl(((Offset) mutableState2.getValue()).unbox-impl()) + Offset.getY-impl(j), 0.0f, pointerInputScope.toPx-0680j_4(Dp.constructor-impl(((Dp) mutableState4.getValue()).unbox-impl() - f2))))));
                }
            }, (Continuation) this, 5, (Object) null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
